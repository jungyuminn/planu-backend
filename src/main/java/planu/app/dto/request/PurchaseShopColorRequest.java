package planu.app.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

public record PurchaseShopColorRequest(
        @NotNull
        @Schema(description = "색상 조합 ID", example = "1")
        Long shopColorId
) {}
