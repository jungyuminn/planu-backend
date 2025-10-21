package planu.app.dto.response.user;

import io.swagger.v3.oas.annotations.media.Schema;

public record CheckDuplicateEmailResponse(
        @Schema(description = "이메일 주소", example = "example@example.com")
        String email,

        @Schema(description = "이메일 중복 여부", example = "true")
        boolean isDuplicate
) {
    public static CheckDuplicateEmailResponse of(String email, boolean isDuplicate) {
        return new CheckDuplicateEmailResponse(email, isDuplicate);
    }
}
