package planu.app.dto.response.todo_someday;

import io.swagger.v3.oas.annotations.media.Schema;

public record UpdateTodoSomedayResponse(
        @Schema(description = "언젠가 할 일 ID", example = "1")
        Long id,

        @Schema(description = "사용자 참조 ID", example = "7ed20cd0-2325-4200-b454-a519c639c3f7")
        String userReferenceId,

        @Schema(description = "카테고리 ID", example = "1")
        Long categoryId,

        @Schema(description = "카테고리 이름", example = "여행")
        String categoryName,

        @Schema(description = "카테고리 색상", example = "ff9d9dff")
        String categoryColor,

        @Schema(description = "언젠가 할 일 이름", example = "가평 여행")
        String title,

        @Schema(description = "언젠가 할 일 메모", example = "가평 여행 준비물")
        String memo,

        @Schema(description = "언제가 할 일 완료 여부", example = "false")
        boolean completed,

        @Schema(description = "언젠가 할 일 고정 여부", example = "false")
        boolean fixed
) {
    public static UpdateTodoSomedayResponse of(Long id, String userReferenceId, Long categoryId, String categoryName, String categoryColor, String title, String memo, boolean completed, boolean fixed) {
        return new UpdateTodoSomedayResponse(id, userReferenceId, categoryId, categoryName, categoryColor, title, memo, completed, fixed);
    }
}
