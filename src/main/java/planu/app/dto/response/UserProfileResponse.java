package planu.app.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import planu.app.entity.Platform;
import planu.app.entity.User;

import java.time.LocalDateTime;

public record UserProfileResponse(
        @Schema(description = "사용자 고유 식별자", example = "uuid-1234-5678")
        String userReferenceId,

        @Schema(description = "사용자 이메일", example = "user@gachon.ac.kr")
        String email,

        @Schema(description = "사용자 이름", example = "홍길동")
        String name,

        @Schema(description = "사용자 권한", example = "USER, ADMIN")
        String role,

        @Schema(description = "프로필 이미지 URL", example = "https://example.com/profile.png")
        String profileImageUrl,

        @Schema(description = "사용자 생성 시간", example = "2023-01-01T12:00:00")
        LocalDateTime createdAt,

        @Schema(description = "플랫폼 정보", example = "GOOGLE, KAKAO, PLANU")
        Platform platform,

        @Schema(description = "자기소개", example = "안녕하세요, 저는 홍길동입니다.")
        String introduction,

        @Schema(description = "사용자가 보유한 다이아 수", example = "100")
        int starCandy,

        @Schema(description = "비공개 여부", example = "false")
        boolean isPrivate
) {
    public static UserProfileResponse from(User user) {
        return new UserProfileResponse(
                user.getUserReferenceId(),
                user.getEmail(),
                user.getName(),
                user.getRole().name(),
                user.getProfileImageUrl(),
                user.getCreatedAt(),
                user.getPlatform(),
                user.getIntroduction(),
                user.getStarCandy(),
                user.isPrivate()
        );
    }
}
