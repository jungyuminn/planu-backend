package planu.app.dto.request.todo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public record UpdateTodoRequest(
        @NotNull(message = "카테고리 ID가 비어있습니다.")
        @Positive(message = "카테고리 ID는 양수여야 합니다.")
        @Schema(description = "카테고리 ID", example = "1")
        Long categoryId,

        @NotBlank(message = "할 일 이름은 비어있거나 공백일 수 없습니다.")
        @Size(max = 30, message = "할 일의 이름은 최대 30자여야 합니다.")
        @Schema(description = "할 일 이름", example = "가평 여행")
        String title,

        @Size(max = 100, message = "할 일의 메모는 최대 100자여야 합니다.")
        @Schema(description = "할 일 메모", example = "가평 여행 준비물")
        String memo,

        @NotEmpty(message = "할 일 날짜는 최소 하나 이상이여야 합니다.")
        @Schema(description = "할 일 날짜", example = "[\"2024-12-30\", \"2024-12-31\"]")
        List<LocalDate> dates,

        @NotNull(message = "할 일 시작 시간이 비어있습니다.")
        @Schema(description = "할 일 시작 시간", example = "09:00")
        LocalTime startTime,

        @NotNull(message = "할 일 종료 시간이 비어있습니다.")
        @Schema(description = "할 일 종료 시간", example = "17:00")
        LocalTime endTime,

        @NotNull(message = "할 일 완료 여부가 비어있습니다.")
        @Schema(description = "할 일 완료 여부", example = "false")
        boolean completed,

        @NotNull(message = "할 일 고정 여부가 비어있습니다.")
        @Schema(description = "할 일 고정 여부", example = "false")
        boolean fixed
) {}
