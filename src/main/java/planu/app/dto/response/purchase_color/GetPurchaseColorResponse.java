package planu.app.dto.response.purchase_color;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

public record GetPurchaseColorResponse(
        @Schema(description = "색상 ID", example = "1")
        Long id,

        @Schema(description = "색상 제목", example = "Blue Moon")
        String title,

        @Schema(description = "색상 설명", example = "소원을 이뤄주는 푸른 보름달")
        String description,

        @Schema(description = "색상 코드 목록", example = "e8f1ff,c5dcff,9ec7ff,75a8ff,4d8bff,2e6dff,1c52e2,1141c2,0f35a3,0a2585")
        List<String> colorCodes,

        @Schema(description = "색상 가격", example = "200")
        int price,

        @Schema(description = "색상 태그", example = "그라데이션")
        String tag
) {
    public static GetPurchaseColorResponse of(Long id, String title, String description, List<String> colorCodes, int price, String tag) {
        return new GetPurchaseColorResponse(id, title, description, colorCodes, price, tag);
    }
}
