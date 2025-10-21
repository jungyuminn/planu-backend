package planu.app.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

public record UpdatePasswordRequest(

        @NotNull
        @Schema(description = "사용자 이메일", example = "user@example.com")
        String email,

        @NotNull
        @Schema(description = "새 비밀번호", example = "newPassword123")
        String newPassword
) {}
