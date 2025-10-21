package planu.app.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import planu.app.dto.response.coupon_usage.GetCouponUsageResponse;
import planu.app.entity.*;
import planu.app.repository.*;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CouponUsageService {

    private final CouponUsageRepository couponUsageRepository;

    @Transactional(readOnly = true)
    public List<GetCouponUsageResponse> getCouponUsage(String userReferenceId) {
        List<CouponUsage> couponUsages = couponUsageRepository.findByUserReferenceId(userReferenceId);
        return couponUsages.stream()
                .map(couponUsage -> GetCouponUsageResponse.of(
                        couponUsage.getId(),
                        couponUsage.getUserReferenceId(),
                        couponUsage.getCoupon().getId()))
                .collect(Collectors.toList());
    }
}
