package planu.app.controller;

import com.google.firebase.auth.FirebaseToken;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import planu.app.api.PublicAuthApiSpecification;
import planu.app.dto.request.*;
import planu.app.dto.response.AuthResponse;
import planu.app.entity.Platform;
import planu.app.entity.User;
import planu.app.service.UserService;
import planu.app.util.JwtUtil;

import java.util.Map;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class PublicAuthController implements PublicAuthApiSpecification {

    private final UserService userService;
    private final JwtUtil jwtUtil;

    @PostMapping("/checkDuplicateEmail")
    public ResponseEntity<String> checkEmailDuplicate(@RequestBody CheckDuplicateEmailRequest request) {
        try {
            String email = request.email();
            boolean isDuplicate = userService.checkDuplicateEmail(email);

            if (isDuplicate) {
                return ResponseEntity.ok("false");
            } else {
                return ResponseEntity.ok("true");
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("이메일 확인 중 오류 발생: " + e.getMessage());
        }
    }

    @PostMapping("/checkExistEmail")
    public ResponseEntity<User> findUserByEmail(@Valid @RequestBody CheckExistEmailRequest checkEmailRequest) {
        try {
            User user = userService.findByEmailAndPlatform(checkEmailRequest.email(), Platform.PLANU);
            if (user == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null); // 사용자 없음
            }
            return ResponseEntity.ok(user); // 사용자 정보 반환
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }
    }

    @Override
    @PostMapping("/sendVerificationCode")
    public ResponseEntity<String> sendVerificationCode(@RequestParam String email) {
        try {
            userService.sendVerificationCode(email);
            return ResponseEntity.ok("인증 코드가 이메일로 발송되었습니다.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("인증 코드 발송 실패: " + e.getMessage());
        }
    }

    @Override
    @PostMapping("/checkVerificationCode")
    public ResponseEntity<String> verifyCode(@RequestParam String email, @RequestParam String code) {
        try {
            userService.verifyCode(email, code);
            return ResponseEntity.ok("인증 코드 확인이 완료되었습니다.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("인증 코드 검증 실패: " + e.getMessage());
        }
    }

    @Override
    @PostMapping("/register")
    public ResponseEntity<String> completeRegistration(@Valid @RequestBody RegistrationRequest registrationRequest) {
        try {
            userService.completeRegistration(registrationRequest);
            return ResponseEntity.ok("회원가입이 완료되었습니다.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @Override
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest loginRequest) {
        User user = userService.findByEmailAndPlatform(loginRequest.email(), Platform.PLANU);

        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(AuthResponse.withMessage("이메일 또는 비밀번호가 올바르지 않습니다."));
        }

        if (!userService.checkPassword(user, loginRequest.password())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(AuthResponse.withMessage("이메일 또는 비밀번호가 올바르지 않습니다."));
        }

        if (!user.isEnabled()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(AuthResponse.withMessage("계정이 활성화되지 않았습니다."));
        }

        String accessToken = jwtUtil.generateUserToken(user);
        String refreshToken = jwtUtil.generateUserRefreshToken(user);

        return ResponseEntity.ok(AuthResponse.of(accessToken, refreshToken));
    }

    @PostMapping("/updatePassword")
    public ResponseEntity<String> updatePassword(@RequestBody UpdatePasswordRequest updatePasswordRequest) {
        try {
            userService.resetPassword(updatePasswordRequest.email(), updatePasswordRequest.newPassword());
            return ResponseEntity.ok("비밀번호가 성공적으로 변경되었습니다.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("비밀번호 재설정 실패: " + e.getMessage());
        }
    }

    @PostMapping("/login/google")
    public ResponseEntity<AuthResponse> googleLogin(@RequestBody Map<String, String> body) {
        String idToken = body.get("idToken");
        if (idToken == null) {
            return ResponseEntity.badRequest().body(AuthResponse.withMessage("ID 토큰이 null입니다."));
        }

        try {
            FirebaseToken firebaseToken = userService.validateIdToken(idToken);

            User user = userService.createUserFromGoogle(firebaseToken);

            // JWT 생성
            String accessToken = jwtUtil.generateUserToken(user);
            String refreshToken = jwtUtil.generateUserRefreshToken(user);

            return ResponseEntity.ok(AuthResponse.of(accessToken, refreshToken));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(AuthResponse.withMessage("Google 로그인 실패: " + e.getMessage()));
        }
    }

    @PostMapping("/login/kakao")
    public ResponseEntity<AuthResponse> kakaoLogin(@RequestBody Map<String, String> body) {
        String email = body.get("email");
        String name = body.get("name");

        if (email == null || name == null) {
            return ResponseEntity.badRequest().body(AuthResponse.withMessage("이메일 또는 이름이 null입니다."));
        }

        try {
            User user = userService.createUserFromKakao(email, name);

            String accessToken = jwtUtil.generateUserToken(user);
            String refreshToken = jwtUtil.generateUserRefreshToken(user);

            return ResponseEntity.ok(AuthResponse.of(accessToken, refreshToken));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(AuthResponse.withMessage("카카오 로그인 실패: " + e.getMessage()));
        }
    }


}
