package planu.app.dto.response.purchase_sticker;

import io.swagger.v3.oas.annotations.media.Schema;

public record PurchaseStickerResponse(
        @Schema(description = "스티커 ID", example = "1")
        Long id
) {
    public static PurchaseStickerResponse of(Long id) {
        return new PurchaseStickerResponse(id);
    }
}
