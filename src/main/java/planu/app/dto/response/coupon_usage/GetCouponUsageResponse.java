package planu.app.dto.response.coupon_usage;

import io.swagger.v3.oas.annotations.media.Schema;

public record GetCouponUsageResponse(
        @Schema(description = "쿠폰 사용 ID", example = "1")
        Long id,

        @Schema(description = "사용자 참조 ID", example = "7ed20cd0-2325-4200-b454-a519c639c3f7")
        String userReferenceId,

        @Schema(description = "쿠폰 ID", example = "1")
        Long couponId
) {
    public static GetCouponUsageResponse of(Long id, String userReferenceId, Long couponId) {
        return new GetCouponUsageResponse(id, userReferenceId, couponId);
    }
}
