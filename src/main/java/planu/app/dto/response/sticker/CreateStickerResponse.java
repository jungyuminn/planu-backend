package planu.app.dto.response.sticker;

import io.swagger.v3.oas.annotations.media.Schema;

public record CreateStickerResponse(
        @Schema(description = "스티커 ID", example = "1")
        Long id
) {
    public static CreateStickerResponse of(Long id) {
        return new CreateStickerResponse(id);
    }
}
