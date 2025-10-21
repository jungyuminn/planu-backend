package planu.app.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import planu.app.api.PurchaseColorApiSpecification;
import planu.app.dto.response.purchase_color.GetPurchaseColorResponse;
import planu.app.dto.response.purchase_color.PurchaseColorResponse;
import planu.app.service.PurchaseColorService;

import java.util.List;

@RestController
@RequestMapping("/purchase_color")
@RequiredArgsConstructor
public class PurchaseColorController implements PurchaseColorApiSpecification {

    private final PurchaseColorService purchaseColorService;

    @PostMapping("/{shopColorId}")
    public ResponseEntity<PurchaseColorResponse> purchaseColor(@RequestAttribute("userReferenceId") String userReferenceId,
                                                               @PathVariable Long shopColorId) {

        PurchaseColorResponse purchaseColorResponse = purchaseColorService.purchaseColor(userReferenceId, shopColorId);

        return ResponseEntity.ok(purchaseColorResponse);
    }

    @GetMapping("/")
    public ResponseEntity<List<GetPurchaseColorResponse>> getPurchaseColor(@RequestAttribute("userReferenceId") String userReferenceId) {

        List<GetPurchaseColorResponse> getPurchaseColorResponses = purchaseColorService.getPurchaseColor(userReferenceId);

        return ResponseEntity.ok(getPurchaseColorResponses);
    }
}
