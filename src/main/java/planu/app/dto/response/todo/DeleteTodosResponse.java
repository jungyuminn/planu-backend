package planu.app.dto.response.todo;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

public record DeleteTodosResponse(
        @Schema(description = "할 일 ID 목록", example = "[1, 2, 3]")
        List<Long> todoIds
) {
    public static DeleteTodosResponse of(List<Long> todoIds) {
        return new DeleteTodosResponse(todoIds);
    }
}