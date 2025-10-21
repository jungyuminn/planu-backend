package planu.app.dto.request.todo_someday;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record UpdateTodoSomedayRequest(
        @NotNull(message = "카테고리 ID가 비어있습니다.")
        @Positive(message = "카테고리 ID는 양수여야 합니다.")
        @Schema(description = "카테고리 ID", example = "1")
        Long categoryId,

        @NotBlank(message = "언젠가 할 일 이름은 비어있거나 공백일 수 없습니다.")
        @Size(max = 30, message = "언젠가 할 일의 이름은 최대 30자여야 합니다.")
        @Schema(description = "언젠가 할 일 이름", example = "가평 여행")
        String title,

        @Size(max = 100, message = "언젠가 할 일의 메모는 최대 100자여야 합니다.")
        @Schema(description = "언젠가 할 일 메모", example = "가평 여행 준비물")
        String memo,

        @NotNull(message = "언젠가 할 일 완료 여부가 비어있습니다.")
        @Schema(description = "언젠가 할 일 완료 여부", example = "false")
        boolean completed,

        @NotNull(message = "언젠가 할 일 고정 여부가 비어있습니다.")
        @Schema(description = "언젠가 할 일 고정 여부", example = "false")
        boolean fixed
) {}
