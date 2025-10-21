package planu.app.dto.response.purchase_color;

import io.swagger.v3.oas.annotations.media.Schema;

public record PurchaseColorResponse(
        @Schema(description = "색상 ID", example = "1")
        Long id
) {
    public static PurchaseColorResponse of(Long id) {
        return new PurchaseColorResponse(id);
    }
}