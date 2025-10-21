package planu.app.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

public record UpdateProfileRequest(
        @NotNull
        @Schema(description = "사용자 이름", example = "홍길동")
        String name,

        @Schema(description = "자기소개", example = "안녕하세요, 저는 홍길동입니다.")
        String introduction,

        @NotNull
        @Schema(description = "비공개 여부", example = "false")
        boolean isPrivate
) {}
