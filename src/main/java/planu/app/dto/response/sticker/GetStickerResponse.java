package planu.app.dto.response.sticker;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDate;

public record GetStickerResponse(
        @Schema(description = "스티커 ID", example = "1")
        Long id,

        @Schema(description = "사용자 참조 ID", example = "7ed20cd0-2325-4200-b454-a519c639c3f7")
        String userReferenceId,

        @Schema(description = "스티커 이미지 URL", example = "https://example.com/sticker.png")
        String imageUrl,

        @Schema(description = "스티커 날짜", example = "2025-03-31")
        LocalDate date
) {
    public static GetStickerResponse of(Long id, String userReferenceId, String imageUrl, LocalDate date) {
        return new GetStickerResponse(id, userReferenceId, imageUrl, date);
    }
}
