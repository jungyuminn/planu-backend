package planu.app.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

public record CheckDuplicateEmailRequest(

        @NotNull
        @Schema(description = "이메일 주소", example = "test@example.com")
        String email
) {}
