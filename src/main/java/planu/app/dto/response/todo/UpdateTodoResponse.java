package planu.app.dto.response.todo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public record UpdateTodoResponse(
        @Schema(description = "할 일 ID", example = "1")
        Long id,

        @Schema(description = "사용자 참조 ID", example = "7ed20cd0-2325-4200-b454-a519c639c3f7")
        String userReferenceId,

        @Schema(description = "카테고리 ID", example = "1")
        Long categoryId,

        @Schema(description = "카테고리 이름", example = "여행")
        String categoryName,

        @Schema(description = "카테고리 색상", example = "ff9d9dff")
        String categoryColor,

        @Schema(description = "할 일 이름", example = "가평 여행")
        String title,

        @Schema(description = "할 일 날짜", example = "[\"2025-01-29\", \"2025-01-30\"]")
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
        List<LocalDate> dates,

        @Schema(description = "할 일 시작 시간", example = "00:00:00")
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm:ss")
        LocalTime startTime,

        @Schema(description = "일정 종료 시간", example = "23:59:00")
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm:ss")
        LocalTime endTime,

        @Schema(description = "할 일 완료 여부", example = "false")
        boolean completed,

        @Schema(description = "할 일 고정 여부", example = "false")
        boolean fixed
) {
    public static UpdateTodoResponse of(Long id, String userReferenceId, Long categoryId, String categoryName, String categoryColor, String title, List<LocalDate> dates, LocalTime startTime, LocalTime endTime, boolean completed, boolean fixed) {
        return new UpdateTodoResponse(id, userReferenceId, categoryId, categoryName, categoryColor, title, dates, startTime, endTime, completed, fixed);
    }
}
