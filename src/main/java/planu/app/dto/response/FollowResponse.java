package planu.app.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

public record FollowResponse(
        @Schema(description = "사용자 UUID", example = "123e4567-e89b-12d3-a456-426614174000")
        String userReferenceId,

        @Schema(description = "사용자 이메일", example = "user@example.com")
        String email,

        @Schema(description = "사용자 이름", example = "홍길동")
        String name,

        @Schema(description = "사용자 프로필 이미지 URL", example = "http://example.com/profile.jpg")
        String profileImageUrl,

        @Schema(description = "사용자 소개", example = "안녕하세요, 저는 개발자입니다.")
        String introduction
) {
    public static FollowResponse of(String userReferenceId, String email, String name, String profileImageUrl, String introduction) {
        return new FollowResponse(userReferenceId, email, name, profileImageUrl, introduction);
    }
}
