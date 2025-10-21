package planu.app.dto.response.category;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

public record DeleteCategoriesResponse(
        @Schema(description = "카테고리 ID 목록", example = "[1, 2, 3]")
        List<Long> categoryIds
) {
    public static DeleteCategoriesResponse of(List<Long> todoIds) {
        return new DeleteCategoriesResponse(todoIds);
    }
}
