package planu.app.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import planu.app.api.CouponApiSpecification;
import planu.app.dto.request.coupon.UseCouponRequest;
import planu.app.dto.response.coupon.GetCouponResponse;
import planu.app.dto.response.coupon.UseCouponResponse;
import planu.app.service.CouponService;

import java.util.List;

@RestController
@RequestMapping("/coupon")
@RequiredArgsConstructor
public class CouponController implements CouponApiSpecification {

    private final CouponService couponService;

    @PostMapping("/")
    public ResponseEntity<UseCouponResponse> useCoupon(@RequestAttribute("userReferenceId") String userReferenceId,
                                                       @RequestBody UseCouponRequest useCouponRequest) {

        UseCouponResponse useCouponResponse = couponService.useCoupon(userReferenceId, useCouponRequest);

        return ResponseEntity.ok(useCouponResponse);
    }

    @GetMapping("/")
    public ResponseEntity<List<GetCouponResponse>> getCoupon(@RequestAttribute("userReferenceId") String userReferenceId) {

        List<GetCouponResponse> getCouponResponses = couponService.getCoupon();

        return ResponseEntity.ok(getCouponResponses);
    }
}
