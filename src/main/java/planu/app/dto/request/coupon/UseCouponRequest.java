package planu.app.dto.request.coupon;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

public record UseCouponRequest(
        @NotNull(message = "쿠폰 코드가 비어있습니다.")
        @Schema(description = "쿠폰 코드", example = "COUPON_123")
        String couponCode
) {}
