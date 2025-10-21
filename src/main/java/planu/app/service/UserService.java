package planu.app.service;

import com.google.cloud.storage.*;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthException;
import com.google.firebase.auth.FirebaseToken;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import planu.app.entity.*;
import planu.app.exception.CustomException;
import planu.app.exception.ErrorCode;
import planu.app.repository.*;
import planu.app.util.JwtUtil;
import planu.app.dto.request.RegistrationRequest;

import java.io.IOException;
import java.util.*;
import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final RedisTemplate<String, String> redisTemplate;
    private final JavaMailSender mailSender;
    private final JwtUtil jwtUtil;
    private final Bucket bucket;
    private final CategoryService categoryService;
    private final CategoryRepository categoryRepository;
    private final TodoRepository todoRepository;
    private final TodoSomedayRepository todoSomedayRepository;
    private final StickerRepository stickerRepository;
    private final PurchaseColorRepository purchaseColorRepository;
    private final PurchaseStickerRepository purchaseStickerRepository;
    private final CouponUsageRepository couponUsageRepository;

    private static final String CHARACTERS = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final int PASSWORD_LENGTH = 8;

    public boolean checkDuplicateEmail(String email) {
        return userRepository.findByEmail(email).isPresent();
    }

    public void sendVerificationCode(String email) {
        try {
            String code = generateVerificationCode();
            redisTemplate.opsForValue().set(email, code, 5, TimeUnit.MINUTES);
            sendVerificationEmail(email, code);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("인증 코드 발송 중 오류 발생: " + e.getMessage());
        }
    }

    private String generateVerificationCode() {
        Random random = new Random();
        return String.format("%06d", random.nextInt(1000000));
    }

    // 이메일 인증코드 발송
    private void sendVerificationEmail(String email, String code) throws Exception {
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true);

        helper.setFrom(new InternetAddress("jungyumin041910@gmail.com", "PlanU"));
        helper.setTo(email);
        helper.setSubject("[PlanU] 이메일 인증번호가 도착했어요!");

        String htmlContent = "<html>"
                + "<head>"
                + "<style>"
                + "body { font-family: Arial, sans-serif; margin: 20px; padding: 20px; background-color: #f8f9fa; }"
                + ".container { background-color: #ffffff; border-radius: 16px; padding: 30px; box-shadow: 0 4px 12px rgba(0, 0, 0, 0.05); max-width: 600px; margin: 0 auto; }"
                + "h1 { color: #0063ff; font-size: 24px; margin-bottom: 8px; }"
                + "h2 { color: #333; font-size: 20px; margin-top: 0; }"
                + "p { color: #666; line-height: 1.6; font-size: 16px; }"
                + ".code-container { background-color: #f8f9fa; border-radius: 12px; padding: 20px; text-align: center; margin: 24px 0; }"
                + ".code { font-size: 32px; font-weight: bold; color: #0063ff; letter-spacing: 4px; }"
                + ".timer { color: #ff6b6b; font-size: 15px; margin-top: 12px; }"
                + ".footer { margin-top: 30px; font-size: 14px; color: #999; text-align: center; }"
                + ".emoji { font-size: 24px; }"
                + "</style>"
                + "</head>"
                + "<body>"
                + "<div class='container'>"
                + "<h2>안녕하세요!</h2>"
                + "<h2>당신을 위한 플래너 플랜유에요! \uD83E\uDD17</h2>"
                + "<p>이메일 인증을 위해 아래 인증번호를 입력해주세요! 💫</p>"
                + "<div class='code-container'>"
                + "<div class='code'>" + code + "</div>"
                + "<div class='timer'>⏰ 인증번호는 5분 동안만 유효해요!</div>"
                + "</div>"
                + "<p style='font-size: 14px; color: #888;'>* 인증번호는 복사하거나 직접 입력하실 수 있어요</p>"
                + "</div>"
                + "<div class='footer'>"
                + "함께 성장할 플랜유가 되도록 할게요! 🌱"
                + "</div>"
                + "</body>"
                + "</html>";

        helper.setText(htmlContent, true);

        mailSender.send(message);
    }

    // 인증코드 검증
    public void verifyCode(String email, String code) {
        String storedCode = redisTemplate.opsForValue().get(email);
        if (storedCode != null && storedCode.equals(code)) {
            redisTemplate.delete(email);
        } else {
            throw new RuntimeException("유효하지 않거나 만료된 인증 코드입니다.");
        }
    }

    // 회원가입
    public void completeRegistration(RegistrationRequest registrationRequest) {
        if (userRepository.findByEmailAndPlatform(registrationRequest.email(), Platform.PLANU).isPresent()) {
            throw new RuntimeException("이미 사용중인 이메일입니다.");
        }

        User user = User.of(
                registrationRequest.email(),
                passwordEncoder.encode(registrationRequest.password()),
                registrationRequest.name(),
                Role.USER,
                Platform.PLANU
        );

        userRepository.save(user);
        categoryService.createDefaultCategory(user.getUserReferenceId());
    }


    public User findByEmail(String email) {
        return userRepository.findByEmail(email).orElse(null);
    }

    public User findByEmailAndPlatform(String email) {
        return userRepository.findByEmailAndPlatform(email, Platform.PLANU).orElse(null);
    }

    public boolean checkPassword(User user, String rawPassword) {
        return passwordEncoder.matches(rawPassword, user.getPassword());
    }

    public void resetPassword(String email, String newPassword) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("이메일이 등록되어 있지 않습니다."));

        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
    }

    // 회원탈퇴
    @Transactional
    public void deleteUser(String userReferenceId) {
        User user = userRepository.findByUserReferenceId(userReferenceId)
                .orElseThrow(() -> new RuntimeException("사용자를 찾을 수 없습니다."));

        // 사용자의 카테고리 목록을 가져온다
        List<Category> categories = categoryRepository.findByUserReferenceId(userReferenceId);

        // 각 카테고리에 속한 할 일 삭제
        for (Category category : categories) {
            todoRepository.deleteByCategoryId(category.getId());
            todoSomedayRepository.deleteByCategoryId(category.getId());
        }

        // 카테고리 삭제
        categoryRepository.deleteAll(categories); // 모든 카테고리 삭제

        // 사용자의 구매 목록을 가져온다
        List<PurchaseColor> purchaseColors = purchaseColorRepository.findByUserReferenceId(userReferenceId);

        // 구매 내역 삭제
        purchaseColorRepository.deleteAll(purchaseColors); // 모든 구매 삭제

        // 사용자의 쿠폰 사용 내역을 가져온다
        List<CouponUsage> couponUsages = couponUsageRepository.findByUserReferenceId(userReferenceId);

        // 쿠폰 사용 내역 삭제
        couponUsageRepository.deleteAll(couponUsages); // 모든 쿠폰 사용 내역 삭제

        // 사용자 스티커 구매 내역 삭제
        List<PurchaseSticker> stickerPurchases = purchaseStickerRepository.findByUserReferenceId(userReferenceId);
        purchaseStickerRepository.deleteAll(stickerPurchases); // 모든 스티커 구매 내역 삭제

        // 사용자의 스티커 목록 삭제
        List<Sticker> stickers = stickerRepository.findByUserReferenceId(userReferenceId);
        stickerRepository.deleteAll(stickers); // 모든 스티커 삭제

        // 사용자 팔로워 목록에서 해당 사용자 제거
        for (User follower : user.getFollowers()) {
            follower.getFollowing().remove(user); // 팔로워의 팔로잉 목록에서 제거
            userRepository.save(follower); // 업데이트된 팔로워 저장
        }

        // 프로필 이미지 삭제
        deleteExistingProfileImage(userReferenceId);

        // 사용자 삭제
        userRepository.delete(user);
    }


    public void updateUser(User user) {
        userRepository.save(user);
    }

    public String encodePassword(String password) {
        return passwordEncoder.encode(password);
    }

    public void blacklistToken(String token) {
        jwtUtil.blacklistUserToken(token);
    }

    public void blacklistUserRefreshToken(String refreshToken) {
        jwtUtil.blacklistUserRefreshToken(refreshToken);
    }

    public User findByUserReferenceId(String userReferenceId) {
        return userRepository.findByUserReferenceId(userReferenceId)
                .orElse(null);
    }

    // 구글 로그인
    public User createUserFromGoogle(FirebaseToken firebaseToken) {
        String email = firebaseToken.getEmail();
        String name = firebaseToken.getName();
        Platform platform = Platform.GOOGLE;

        Optional<User> existingUser = userRepository.findByEmail(email);
        if (existingUser.isPresent()) {
            return existingUser.get();
        }

        User newUser = User.of(email, "", name, Role.USER, platform);
        User savedUser = userRepository.save(newUser);

        categoryService.createDefaultCategory(savedUser.getUserReferenceId());

        return savedUser;
    }

    // Firebase 토큰 검증
    public FirebaseToken validateIdToken(String idToken) throws FirebaseAuthException {
        return FirebaseAuth.getInstance().verifyIdToken(idToken);
    }

    // 카카오 로그인
    public User createUserFromKakao(String email, String name) {
        Platform platform = Platform.KAKAO;

        Optional<User> existingUser = userRepository.findByEmail(email);
        if (existingUser.isPresent()) {
            return existingUser.get();
        }

        User newUser = User.of(email, "", name, Role.USER, platform);
        User savedUser = userRepository.save(newUser);

        categoryService.createDefaultCategory(savedUser.getUserReferenceId());

        return savedUser;
    }


    public User findByEmailAndPlatform(String email, Platform platform) {
        return userRepository.findByEmailAndPlatform(email, platform)
                .orElse(null);
    }

    // 팔로우
    public void followUser(String followerEmail, String followedEmail) {
        User follower = userRepository.findByEmail(followerEmail)
                .orElseThrow(() -> new RuntimeException("팔로워를 찾을 수 없습니다."));
        User followed = userRepository.findByEmail(followedEmail)
                .orElseThrow(() -> new RuntimeException("팔로우할 사용자를 찾을 수 없습니다."));

        // 팔로우 관계 추가
        if (!follower.getFollowing().contains(followed)) {
            follower.getFollowing().add(followed);
            followed.getFollowers().add(follower);
            userRepository.save(follower);
        } else {
            throw new RuntimeException("이미 팔로우하고 있는 사용자입니다.");
        }
    }

    // 언팔로우
    public void unfollowUser(String followerEmail, String followedEmail) {
        User follower = userRepository.findByEmail(followerEmail)
                .orElseThrow(() -> new RuntimeException("팔로워를 찾을 수 없습니다."));
        User followed = userRepository.findByEmail(followedEmail)
                .orElseThrow(() -> new RuntimeException("팔로우할 사용자를 찾을 수 없습니다."));

        // 팔로우 관계 제거
        if (follower.getFollowing().remove(followed)) {
            followed.getFollowers().remove(follower);
            userRepository.save(follower);
        } else {
            throw new RuntimeException("팔로우하고 있지 않은 사용자입니다.");
        }
    }

    // 팔로잉 리스트 조회
    public List<User> getFollowingList(String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("사용자를 찾을 수 없습니다."));
        return user.getFollowing();
    }

    // 팔로우 리스트 조회
    public List<User> getFollowersList(String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("사용자를 찾을 수 없습니다."));
        return user.getFollowers();
    }

    // 이메일 및 이름으로 조회
    public List<User> findByEmailOrName(String email, String name) {
        List<User> users = new ArrayList<>();

        if (email != null && !email.isEmpty()) {
            userRepository.findByEmail(email)
                    .filter(user -> !user.isPrivate())
                    .ifPresent(users::add);
        }

        if (name != null && !name.isEmpty()) {
            List<User> nameResults = userRepository.findByName(name);
            users.addAll(nameResults.stream()
                    .filter(user -> !user.isPrivate())
                    .toList());
        }

        return users;
    }

    // 프로필 이미지 업로드
    public String uploadProfileImage(String userReferenceId, MultipartFile file) {
        List<String> allowedContentTypes = Arrays.asList("image/jpeg", "image/png", "image/gif");

        if (!allowedContentTypes.contains(file.getContentType())) {
            throw new RuntimeException("허용되지 않는 파일 형식입니다. JPEG, PNG, GIF 형식만 가능합니다.");
        }

        try {
            deleteExistingProfileImage(userReferenceId);

            String fileName = "profile_image/" + userReferenceId + "/" + file.getOriginalFilename();
            bucket.create(fileName, file.getInputStream(), file.getContentType());
            return String.format("https://storage.googleapis.com/%s/%s", bucket.getName(), fileName);
        } catch (IOException e) {
            throw new RuntimeException("프로필 이미지 업로드 실패: " + e.getMessage());
        }
    }

    // 프로필 이미지 업데이트
    public void updateUserProfileImage(String userReferenceId, MultipartFile file) {
        String imageUrl = uploadProfileImage(userReferenceId, file);
        User user = findByUserReferenceId(userReferenceId);
        if (user != null) {
            user.setProfileImageUrl(imageUrl);
            updateUser(user);
        } else {
            throw new RuntimeException("사용자를 찾을 수 없습니다.");
        }
    }

    // 프로필 이미지 삭제
    public void deleteExistingProfileImage(String userReferenceId) {
        String existingFileName = "profile_image/" + userReferenceId + "/";

        for (Blob blob : bucket.list().iterateAll()) {
            if (blob.getName().startsWith(existingFileName)) {
                blob.delete();
            }
        }

        User user = userRepository.findByUserReferenceId(userReferenceId)
                .orElseThrow(() -> new RuntimeException("사용자를 찾을 수 없습니다."));
        user.setProfileImageUrl(null);
        userRepository.save(user);
    }

    // 프로필 업데이트
    public void updateProfile(String userReferenceId, String newName, String newIntroduction, boolean isPrivate) {
        User user = userRepository.findByUserReferenceId(userReferenceId)
                .orElseThrow(() -> new RuntimeException("사용자를 찾을 수 없습니다."));

        if (newName != null && !newName.isEmpty()) {
            user.setName(newName);
        }

        user.setIntroduction(newIntroduction);
        user.setPrivate(isPrivate); // 비공개 여부 설정

        userRepository.save(user); // 변경 사항 저장
    }

    public void updateUserStarCandy(String userReferenceId, int starCandy) {
        User user = userRepository.findByUserReferenceId(userReferenceId)
                .orElseThrow(() -> new CustomException(ErrorCode.USER_NOT_FOUND));

        user.setStarCandy(user.getStarCandy() + starCandy);
        userRepository.save(user);
    }
}
