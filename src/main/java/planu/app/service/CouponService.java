package planu.app.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import planu.app.dto.request.coupon.UseCouponRequest;
import planu.app.dto.response.coupon.GetCouponResponse;
import planu.app.dto.response.coupon.UseCouponResponse;
import planu.app.entity.*;
import planu.app.exception.CustomException;
import planu.app.exception.ErrorCode;
import planu.app.repository.*;

import java.time.LocalDateTime;
import java.util.*;

@Service
@RequiredArgsConstructor
public class CouponService {

    private final CouponRepository couponRepository;
    private final CouponUsageRepository couponUsageRepository;
    private final UserService userService;

    @Transactional(readOnly = true)
    public List<GetCouponResponse> getCoupon() {
        List<Coupon> coupons = couponRepository.findAll();
        LocalDateTime now = LocalDateTime.now();

        return coupons.stream()
                .filter(coupon -> coupon.getExpirationDate().isAfter(now))
                .map(coupon -> GetCouponResponse.of(
                        coupon.getId(),
                        coupon.getCouponCode(),
                        coupon.getDescription(),
                        coupon.getRewardStarCandy(),
                        coupon.getExpirationDate().toString()
                ))
                .toList();
    }

    @Transactional
    public UseCouponResponse useCoupon(String userReferenceId, UseCouponRequest useCouponRequest) {
        Coupon coupon = validateCoupon(useCouponRequest.couponCode());
        validateCouponUsage(userReferenceId, coupon);
        saveCouponUsage(userReferenceId, coupon);
        userService.updateUserStarCandy(userReferenceId, coupon.getRewardStarCandy());

        return UseCouponResponse.of(
                coupon.getId(),
                userReferenceId,
                coupon.getCouponCode(),
                coupon.getDescription(),
                coupon.getRewardStarCandy(),
                coupon.getExpirationDate().toString()
        );
    }

    private Coupon validateCoupon(String couponCode) {
        Coupon coupon = couponRepository.findByCouponCode(couponCode)
                .orElseThrow(() -> new CustomException(ErrorCode.COUPON_NOT_FOUND));

        if (isExpired(coupon)) {
            throw new CustomException(ErrorCode.COUPON_EXPIRED);
        }

        return coupon;
    }

    private boolean isExpired(Coupon coupon) {
        return coupon.getExpirationDate().isBefore(LocalDateTime.now());
    }

    private void validateCouponUsage(String userReferenceId, Coupon coupon) {
        if (couponUsageRepository.findByUserReferenceIdAndCoupon(userReferenceId, coupon).isPresent()) {
            throw new CustomException(ErrorCode.COUPON_ALREADY_USED);
        }
    }

    private void saveCouponUsage(String userReferenceId, Coupon coupon) {
        CouponUsage couponUsage = CouponUsage.of(userReferenceId, coupon);
        couponUsageRepository.save(couponUsage);
    }
}