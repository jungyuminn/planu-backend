package planu.app.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import planu.app.dto.response.purchase_sticker.GetPurchaseStickerResponse;
import planu.app.dto.response.purchase_sticker.PurchaseStickerResponse;

import java.util.List;

@Tag(name = "스티커 구매 API", description = "스티커 구매 및 내역 조회 API")
@RestController
@RequestMapping("/purchase_sticker")
public interface PurchaseStickerApiSpecification {

    @Operation(summary = "스티커 구매", 
            description = "상점에서 스티커를 구매합니다.",
            security = @SecurityRequirement(name = "Authorization"))
    @PostMapping("/{shopStickerId}")
    ResponseEntity<PurchaseStickerResponse> purchaseSticker(
            @Parameter(hidden = true) @RequestAttribute("userReferenceId") String userReferenceId,
            @Parameter(description = "구매할 스티커 ID") @PathVariable Long shopStickerId);

    @Operation(summary = "내 구매 스티커 목록 조회", 
            description = "로그인한 사용자가 구매한 스티커 목록을 조회합니다.",
            security = @SecurityRequirement(name = "Authorization"))
    @GetMapping("/")
    ResponseEntity<List<GetPurchaseStickerResponse>> getPurchaseSticker(
            @Parameter(hidden = true) @RequestAttribute("userReferenceId") String userReferenceId);
}


