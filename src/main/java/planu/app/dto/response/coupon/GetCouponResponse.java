package planu.app.dto.response.coupon;

import io.swagger.v3.oas.annotations.media.Schema;

public record GetCouponResponse(
        @Schema(description = "쿠폰 ID", example = "1")
        Long id,

        @Schema(description = "쿠폰 코드", example = "PLANU2025")
        String couponCode,

        @Schema(description = "쿠폰 설명", example = "2025년 새해 쿠폰")
        String description,

        @Schema(description = "쿠폰 별사탕 보상", example = "10000")
        int rewardStarCandy,

        @Schema(description = "쿠폰 만료 날짜", example = "2023-12-31T23:59:59")
        String expirationDate
) {
    public static GetCouponResponse of(Long id, String couponCode, String description, int rewardStarCandy, String expirationDate) {
        return new GetCouponResponse(id, couponCode, description, rewardStarCandy, expirationDate);
    }
}
