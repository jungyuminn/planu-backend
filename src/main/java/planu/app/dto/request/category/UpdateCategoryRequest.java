package planu.app.dto.request.category;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record UpdateCategoryRequest(
        @NotNull(message = "카테고리 ID가 비어있습니다.")
        @Positive(message = "카테고리 ID는 양수여야 합니다.")
        @Schema(description = "카테고리 ID", example = "1")
        Long categoryId,

        @NotNull(message = "카테고리 이름이 비어있습니다.")
        @Size(max = 10, message = "카테고리 이름은 최대 10자여야 합니다.")
        @Schema(description = "카테고리 이름", example = "수업")
        String name,

        @NotNull(message = "카테고리 색깔이 비어있습니다.")
        @Size(max = 8, message = "카테고리 색상은 최대 8자여야 합니다.")
        @Schema(description = "카테고리 색깔", example = "ff9d9dff")
        String color,

        @NotNull(message = "카테고리 비공개 여부가 비어있습니다.")
        @Schema(description = "비공개 여부", example = "true")
        boolean isPrivate
) {}
