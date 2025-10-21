package planu.app.dto.response.shop_sticker;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

public record GetShopStickerOrderedBySalesResponse(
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
        String tag,

        @Schema(description = "스티커 판매 수량", example = "1")
        Long purchaseStickerCount
) {
    public static GetShopStickerOrderedBySalesResponse of(Long id, String title, String description, List<String> imageUrls, int price, String tag, Long purchaseStickerCount) {
        return new GetShopStickerOrderedBySalesResponse(id, title, description, imageUrls, price, tag, purchaseStickerCount);
    }
}
