package planu.app.dto.request.shop;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

public record PurchaseStickerRequest(
        @NotNull
        @Schema(description = "구매할 스티커 ID", example = "1")
        Long shopStickerId
) {}
