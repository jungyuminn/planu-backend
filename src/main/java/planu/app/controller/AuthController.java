package planu.app.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import org.springframework.web.multipart.MultipartFile;
import planu.app.api.AuthApiSpecification;
import planu.app.dto.request.*;
import planu.app.dto.response.*;
import planu.app.entity.*;
import planu.app.service.UserService;
import planu.app.util.JwtUtil;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController implements AuthApiSpecification {

    private final UserService userService;
    private final JwtUtil jwtUtil;

    @Override
    @PostMapping("/changePassword")
    public ResponseEntity<String> changePassword(@RequestHeader("Authorization") String token, @Valid @RequestBody ChangePasswordRequest changePasswordRequest) {
        if (!jwtUtil.validateUserToken(token)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("유효하지 않은 토큰입니다.");
        }

        try {
            String email = jwtUtil.getUserEmailFromToken(token);
            User user = userService.findByEmail(email);

            if (userService.checkPassword(user, changePasswordRequest.currentPassword())) {
                user.setPassword(userService.encodePassword(changePasswordRequest.newPassword()));
                userService.updateUser(user);
                return ResponseEntity.ok("비밀번호가 성공적으로 변경되었습니다.");
            } else {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("현재 비밀번호가 올바르지 않습니다.");
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("비밀번호 변경 실패: " + e.getMessage());
        }
    }

    @Override
    @PostMapping("/logout")
    public ResponseEntity<String> logout(@RequestHeader("Authorization") String token, @RequestHeader("Refresh-Token") String refreshToken) {
        try {
            String jwtToken = token.startsWith("Bearer ") ? token.substring(7) : token;

            userService.blacklistToken(jwtToken);
            userService.blacklistUserRefreshToken(refreshToken);

            return ResponseEntity.ok("로그아웃 되었습니다.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("로그아웃 실패: " + e.getMessage());
        }
    }

    @Override
    @PostMapping("/unregister")
    public ResponseEntity<String> deleteAccount(@RequestHeader("Authorization") String token) {
        if (!jwtUtil.validateUserToken(token)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("유효하지 않은 토큰입니다.");
        }

        try {
            String userReferenceId = jwtUtil.getUserReferenceIdFromToken(token);
            userService.deleteUser(userReferenceId);
            userService.blacklistToken(token);
            return ResponseEntity.ok("회원 탈퇴가 완료되었습니다.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("회원 탈퇴 실패: " + e.getMessage());
        }
    }

    @Override
    @GetMapping("/profile")
    public ResponseEntity<UserProfileResponse> getProfile(@RequestHeader("Authorization") String token) {
        if (!jwtUtil.validateUserToken(token)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
        }

        try {
            String userReferenceId = jwtUtil.getUserReferenceIdFromToken(token);

            User user = userService.findByUserReferenceId(userReferenceId);
            if (user == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
            }

            UserProfileResponse userProfileResponse = UserProfileResponse.from(user);
            return ResponseEntity.ok(userProfileResponse);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }
    }

    @PostMapping("/updateProfile")
    public ResponseEntity<String> updateProfile(
            @RequestHeader("Authorization") String token,
            @RequestBody UpdateProfileRequest updateProfileRequest) {

        if (!jwtUtil.validateUserToken(token)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("유효하지 않은 토큰입니다.");
        }

        try {
            String userReferenceId = jwtUtil.getUserReferenceIdFromToken(token);
            userService.updateProfile(userReferenceId,
                    updateProfileRequest.name(),
                    updateProfileRequest.introduction(),
                    updateProfileRequest.isPrivate());

            return ResponseEntity.ok("프로필이 성공적으로 업데이트되었습니다.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("프로필 업데이트 실패: " + e.getMessage());
        }
    }

    @PostMapping("/updateProfileImage")
    public ResponseEntity<String> updateProfileImage(
            @RequestHeader("Authorization") String token,
            @RequestParam("file") MultipartFile file) {

        if (!jwtUtil.validateUserToken(token)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("유효하지 않은 토큰입니다.");
        }

        // 파일 존재 여부 확인
        if (file.isEmpty()) {
            return ResponseEntity.badRequest().body("파일이 비어 있습니다.");
        }

        try {
            String userReferenceId = jwtUtil.getUserReferenceIdFromToken(token);
            userService.updateUserProfileImage(userReferenceId, file);
            return ResponseEntity.ok("프로필 이미지가 성공적으로 업데이트되었습니다.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("프로필 이미지 업데이트 실패: " + e.getMessage());
        }
    }

    @PostMapping("/deleteProfileImage")
    public ResponseEntity<String> deleteProfileImage(@RequestHeader("Authorization") String token) {
        if (!jwtUtil.validateUserToken(token)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("유효하지 않은 토큰입니다.");
        }

        try {
            String userReferenceId = jwtUtil.getUserReferenceIdFromToken(token);
            userService.deleteExistingProfileImage(userReferenceId); // 기존 프로필 이미지 삭제
            return ResponseEntity.ok("프로필 이미지가 성공적으로 삭제되었습니다.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("프로필 이미지 삭제 실패: " + e.getMessage());
        }
    }



    @Override
    @PostMapping("/refresh-token")
    public ResponseEntity<TokenResponse> refreshToken(@RequestHeader("Authorization") String refreshToken) {
        if (!jwtUtil.validateUserRefreshToken(refreshToken)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(TokenResponse.withMessage("유효하지 않은 Refresh Token입니다."));
        }
        try {
            String email = jwtUtil.getUserEmailFromToken(refreshToken);
            User user = userService.findByEmail(email);
            String newAccessToken = jwtUtil.generateUserToken(user);
            return ResponseEntity.ok(TokenResponse.of(newAccessToken, refreshToken));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(TokenResponse.withMessage("Access Token 재발급 실패: " + e.getMessage()));
        }
    }


    @GetMapping("/validate-token")
    public ResponseEntity<Void> validateToken(@RequestHeader("Authorization") String token) {
        if (!jwtUtil.validateUserToken(token)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build(); // 유효하지 않은 경우
        }

        return ResponseEntity.ok().build(); // 유효한 경우
    }

    @PostMapping("/follow")
    public ResponseEntity<Map<String, String>> followUser(@RequestHeader("Authorization") String token, @RequestBody FollowRequest followRequest) {
        Map<String, String> response = new HashMap<>();
        if (!jwtUtil.validateUserToken(token)) {
            response.put("error", "유효하지 않은 토큰입니다.");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }

        try {
            String followerEmail = jwtUtil.getUserEmailFromToken(token);
            userService.followUser(followerEmail, followRequest.followedEmail());
            response.put("message", "팔로우 성공");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("error", "팔로우 실패: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }

    @PostMapping("/unfollow")
    public ResponseEntity<Map<String, String>> unfollowUser(@RequestHeader("Authorization") String token, @RequestBody FollowRequest followRequest) {
        Map<String, String> response = new HashMap<>();
        if (!jwtUtil.validateUserToken(token)) {
            response.put("error", "유효하지 않은 토큰입니다.");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }

        try {
            String followerEmail = jwtUtil.getUserEmailFromToken(token);
            userService.unfollowUser(followerEmail, followRequest.followedEmail());
            response.put("message", "언팔로우 성공");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("error", "언팔로우 실패: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }

    @GetMapping("/following")
    public ResponseEntity<List<FollowResponse>> getFollowing(@RequestHeader("Authorization") String token) {
        if (!jwtUtil.validateUserToken(token)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
        }

        String userEmail = jwtUtil.getUserEmailFromToken(token);
        List<User> followingList = userService.getFollowingList(userEmail);

        // User 객체를 FollowResponse로 변환
        List<FollowResponse> responseList = followingList.stream()
                .map(user -> FollowResponse.of(
                        user.getUserReferenceId(),
                        user.getEmail(),
                        user.getName(),
                        user.getProfileImageUrl(),
                        user.getIntroduction()))
                .toList();

        return ResponseEntity.ok(responseList);
    }

    @GetMapping("/followers")
    public ResponseEntity<List<FollowResponse>> getFollowers(@RequestHeader("Authorization") String token) {
        if (!jwtUtil.validateUserToken(token)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
        }

        String userEmail = jwtUtil.getUserEmailFromToken(token);
        List<User> followersList = userService.getFollowersList(userEmail);

        // User 객체를 FollowResponse로 변환
        List<FollowResponse> responseList = followersList.stream()
                .map(user -> FollowResponse.of(
                        user.getUserReferenceId(),
                        user.getEmail(),
                        user.getName(),
                        user.getProfileImageUrl(),
                        user.getIntroduction()))
                .toList();

        return ResponseEntity.ok(responseList);
    }

    @PostMapping("/findUser")
    public ResponseEntity<List<UserProfileResponse>> findUserByEmailOrName(
            @RequestHeader("Authorization") String token,
            @Valid @RequestBody UserSearchRequest userSearchRequest) {

        if (!jwtUtil.validateUserToken(token)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
        }

        String requestingUserEmail = jwtUtil.getUserEmailFromToken(token);

        try {
            List<User> users = userService.findByEmailOrName(userSearchRequest.email(), userSearchRequest.name());

            List<UserProfileResponse> userProfileResponses = users.stream()
                    .filter(user -> !user.getEmail().equals(requestingUserEmail)) // 자신 제외
                    .map(UserProfileResponse::from) // 변환
                    .collect(Collectors.toList());

            return ResponseEntity.ok(userProfileResponses); // 결과 반환
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }
    }

    @GetMapping("/followings/{email}")
    public ResponseEntity<List<FollowResponse>> getUserFollowings(@RequestHeader("Authorization") String token, @PathVariable String email) {
        if (!jwtUtil.validateUserToken(token)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
        }

        List<User> followingList = userService.getFollowingList(email);

        List<FollowResponse> responseList = followingList.stream()
                .map(user -> FollowResponse.of(
                        user.getUserReferenceId(),
                        user.getEmail(),
                        user.getName(),
                        user.getProfileImageUrl(),
                        user.getIntroduction()))
                .collect(Collectors.toList());

        return ResponseEntity.ok(responseList);
    }

    @GetMapping("/followers/{email}")
    public ResponseEntity<List<FollowResponse>> getUserFollowers(@RequestHeader("Authorization") String token, @PathVariable String email) {
        if (!jwtUtil.validateUserToken(token)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
        }

        List<User> followersList = userService.getFollowersList(email);

        List<FollowResponse> responseList = followersList.stream()
                .map(user -> FollowResponse.of(
                        user.getUserReferenceId(),
                        user.getEmail(),
                        user.getName(),
                        user.getProfileImageUrl(),
                        user.getIntroduction()))
                .collect(Collectors.toList());

        return ResponseEntity.ok(responseList);
    }
}
