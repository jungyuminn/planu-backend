package planu.app.dto.response.coupon;

import io.swagger.v3.oas.annotations.media.Schema;

public record UseCouponResponse(
        @Schema(description = "쿠폰 ID", example = "1")
        Long id,

        @Schema(description = "사용자 참조 ID", example = "7ed20cd0-2325-4200-b454-a519c639c3f7")
        String userReferenceId,

        @Schema(description = "쿠폰 코드", example = "PLANU2025")
        String couponCode,

        @Schema(description = "쿠폰 설명", example = "2025년 새해 쿠폰")
        String description,

        @Schema(description = "쿠폰 별사탕 보상", example = "10000")
        int rewardStarCandy,

        @Schema(description = "쿠폰 만료 날짜", example = "2023-12-31T23:59:59")
        String expirationDate
) {
    public static UseCouponResponse of(Long id, String userReferenceId, String couponCode, String description, int rewardStarCandy, String expirationDate) {
        return new UseCouponResponse(id, userReferenceId, couponCode, description, rewardStarCandy, expirationDate);
    }
}
