package planu.app.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import planu.app.dto.response.coupon_usage.GetCouponUsageResponse;

import java.util.List;

@Tag(name = "쿠폰 사용내역 API", description = "쿠폰 사용 내역 조회 API")
@RestController
@RequestMapping("/coupon_usage")
public interface CouponUsageApiSpecification {

    @Operation(summary = "쿠폰 사용 내역 조회", 
            description = "로그인한 사용자의 쿠폰 사용 내역을 조회합니다.",
            security = @SecurityRequirement(name = "Authorization"))
    @GetMapping("/")
    ResponseEntity<List<GetCouponUsageResponse>> getCouponUsage(
            @Parameter(hidden = true) @RequestAttribute("userReferenceId") String userReferenceId);
}


