package planu.app.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

public record ChangePasswordRequest(
        @NotNull
        @Schema(description = "현재 비밀번호", example = "currentpassword123")
        String currentPassword,

        @NotNull
        @Schema(description = "새 비밀번호", example = "newpassword123!")
        String newPassword
) {}