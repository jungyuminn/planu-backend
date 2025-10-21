package planu.app.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;

public record UserSearchRequest(

        @Email
        @Schema(description = "사용자의 이메일 주소", example = "user@example.com")
        String email,

        @Schema(description = "사용자의 이름", example = "홍길동")
        String name
) {}
