package planu.app.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import planu.app.dto.response.purchase_color.GetPurchaseColorResponse;
import planu.app.dto.response.purchase_color.PurchaseColorResponse;

import java.util.List;

@Tag(name = "컬러 구매 API", description = "컬러 구매 및 내역 조회 API")
@RestController
@RequestMapping("/purchase_color")
public interface PurchaseColorApiSpecification {

    @Operation(summary = "컬러 구매", 
            description = "상점에서 컬러를 구매합니다.",
            security = @SecurityRequirement(name = "Authorization"))
    @PostMapping("/{shopColorId}")
    ResponseEntity<PurchaseColorResponse> purchaseColor(
            @Parameter(hidden = true) @RequestAttribute("userReferenceId") String userReferenceId,
            @Parameter(description = "구매할 컬러 ID") @PathVariable Long shopColorId);

    @Operation(summary = "내 구매 컬러 목록 조회", 
            description = "로그인한 사용자가 구매한 컬러 목록을 조회합니다.",
            security = @SecurityRequirement(name = "Authorization"))
    @GetMapping("/")
    ResponseEntity<List<GetPurchaseColorResponse>> getPurchaseColor(
            @Parameter(hidden = true) @RequestAttribute("userReferenceId") String userReferenceId);
}


