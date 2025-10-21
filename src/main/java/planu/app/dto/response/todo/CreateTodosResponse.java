package planu.app.dto.response.todo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

public record CreateTodosResponse(
        @Schema(description = "할 일 ID 목록", example = "[1, 2, 3]")
        List<Long> todoIds
) {
    public static CreateTodosResponse of(List<Long> todoIds) {
        return new CreateTodosResponse(todoIds);
    }
}
