package planu.app.dto.response.category;

import io.swagger.v3.oas.annotations.media.Schema;

public record UpdateCategoryResponse(
        @Schema(description = "카테고리 ID", example = "1")
        Long id,

        @Schema(description = "카테고리 이름", example = "여행")
        String name,

        @Schema(description = "카테고리 색상", example = "ff9d9dff")
        String color,

        @Schema(description = "카테고리 비공개 여부", example = "false")
        boolean isPrivate
) {
    public static UpdateCategoryResponse of(Long id, String name, String color, boolean isPrivate) {
        return new UpdateCategoryResponse(id, name, color, isPrivate);
    }
}
