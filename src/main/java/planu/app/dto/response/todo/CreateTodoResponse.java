package planu.app.dto.response.todo;

import io.swagger.v3.oas.annotations.media.Schema;

public record CreateTodoResponse(
        @Schema(description = "할 일 ID", example = "1")
        Long id
) {
    public static CreateTodoResponse of(Long id) {
        return new CreateTodoResponse(id);
    }
}
