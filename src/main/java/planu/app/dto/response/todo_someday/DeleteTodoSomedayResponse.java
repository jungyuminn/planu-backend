package planu.app.dto.response.todo_someday;

import io.swagger.v3.oas.annotations.media.Schema;

public record DeleteTodoSomedayResponse(
        @Schema(description = "언젠가 할 일 ID", example = "1")
        Long id
) {
    public static DeleteTodoSomedayResponse of(Long id) {
        return new DeleteTodoSomedayResponse(id);
    }
}
