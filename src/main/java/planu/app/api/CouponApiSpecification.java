package planu.app.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import planu.app.dto.request.coupon.UseCouponRequest;
import planu.app.dto.response.coupon.GetCouponResponse;
import planu.app.dto.response.coupon.UseCouponResponse;

import java.util.List;

@Tag(name = "쿠폰 API", description = "쿠폰 조회 및 사용 API")
@RestController
@RequestMapping("/coupon")
public interface CouponApiSpecification {

    @Operation(summary = "쿠폰 사용", 
            description = "쿠폰을 사용합니다.",
            security = @SecurityRequirement(name = "Authorization"))
    @PostMapping("/")
    ResponseEntity<UseCouponResponse> useCoupon(
            @Parameter(hidden = true) @RequestAttribute("userReferenceId") String userReferenceId,
            @Parameter(description = "쿠폰 사용 정보") @RequestBody UseCouponRequest useCouponRequest);

    @Operation(summary = "쿠폰 목록 조회", 
            description = "사용 가능한 쿠폰 목록을 조회합니다.",
            security = @SecurityRequirement(name = "Authorization"))
    @GetMapping("/")
    ResponseEntity<List<GetCouponResponse>> getCoupon(
            @Parameter(hidden = true) @RequestAttribute("userReferenceId") String userReferenceId);
}


