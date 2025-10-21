package planu.app.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import planu.app.api.CouponUsageApiSpecification;
import planu.app.dto.response.coupon_usage.GetCouponUsageResponse;
import planu.app.service.CouponUsageService;

import java.util.List;

@RestController
@RequestMapping("/coupon_usage")
@RequiredArgsConstructor
public class CouponUsageController implements CouponUsageApiSpecification {

    private final CouponUsageService couponUsageService;

    @GetMapping("/")
    public ResponseEntity<List<GetCouponUsageResponse>> getCouponUsage(@RequestAttribute("userReferenceId") String userReferenceId) {

        List<GetCouponUsageResponse> getCouponUsageResponses = couponUsageService.getCouponUsage(userReferenceId);

        return ResponseEntity.ok(getCouponUsageResponses);
    }
}
