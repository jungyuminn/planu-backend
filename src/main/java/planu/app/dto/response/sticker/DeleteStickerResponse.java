package planu.app.dto.response.sticker;

import io.swagger.v3.oas.annotations.media.Schema;

public record DeleteStickerResponse(
        @Schema(description = "스티커 ID", example = "1")
        Long id
) {
    public static DeleteStickerResponse of(Long id) {
        return new DeleteStickerResponse(id);
    }
}
