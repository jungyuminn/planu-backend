package planu.app.dto.response.category;

import io.swagger.v3.oas.annotations.media.Schema;

public record CreateCategoryResponse(
        @Schema(description = "카테고리 ID", example = "1")
        Long id
) {
    public static CreateCategoryResponse of(Long id) {
        return new CreateCategoryResponse(id);
    }
}
