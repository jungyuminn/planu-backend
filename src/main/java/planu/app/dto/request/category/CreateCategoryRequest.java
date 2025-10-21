package planu.app.dto.request.category;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateCategoryRequest(
        @NotNull(message = "카테고리 이름이 비어있습니다.")
        @Size(max = 10, message = "카테고리 이름은 최대 10자여야 합니다.")
        @Schema(description = "카테고리 이름", example = "여행")
        String name,

        @NotNull(message = "카테고리 색깔이 비어있습니다.")
        @Size(max = 8, message = "카테고리 색상은 최대 8자여야 합니다.")
        @Schema(description = "카테고리 색상", example = "ff9d9dff")
        String color,

        @NotNull(message = "카테고리 비공개 여부가 비어있습니다.")
        @Schema(description = "카테고리 비공개 여부", example = "true")
        boolean isPrivate
) {
    public static CreateCategoryRequest of(String name, String color, boolean isPrivate) {
        return new CreateCategoryRequest(name, color, isPrivate);
    }
}
