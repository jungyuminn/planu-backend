package planu.app.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

public record FollowRequest(
        @NotNull
        @Schema(description = "팔로우할 사용자의 이메일", example = "example@domain.com")
        String followedEmail
) {}
