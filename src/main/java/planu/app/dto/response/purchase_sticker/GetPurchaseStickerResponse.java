package planu.app.dto.response.purchase_sticker;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

public record GetPurchaseStickerResponse(
        @Schema(description = "스티커 ID", example = "1")
        Long id,

        @Schema(description = "스티커 제목", example = "바니바니즈")
        String title,

        @Schema(description = "스티커 설명", example = "귀여운 바니 스티커")
        String description,

        @Schema(description = "스티커 이미지 URL 목록")
        List<String> imageUrls,

        @Schema(description = "스티커 가격", example = "10000")
        int price,

        @Schema(description = "스티커 태그", example = "동물")
        String tag
) {
    public static GetPurchaseStickerResponse of(Long id, String title, String description, List<String> imageUrls, int price, String tag) {
        return new GetPurchaseStickerResponse(id, title, description, imageUrls, price, tag);
    }
}
