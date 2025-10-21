package planu.app.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import planu.app.api.PurchaseStickerApiSpecification;
import planu.app.dto.response.purchase_sticker.GetPurchaseStickerResponse;
import planu.app.dto.response.purchase_sticker.PurchaseStickerResponse;
import planu.app.service.PurchaseStickerService;

import java.util.List;

@RestController
@RequestMapping("/purchase_sticker")
@RequiredArgsConstructor
public class PurchaseStickerController implements PurchaseStickerApiSpecification {

    private final PurchaseStickerService purchaseStickerService;

    @PostMapping("/{shopStickerId}")
    public ResponseEntity<PurchaseStickerResponse> purchaseSticker(@RequestAttribute("userReferenceId") String userReferenceId,
                                                                   @PathVariable Long shopStickerId) {

        PurchaseStickerResponse purchaseStickerResponse = purchaseStickerService.purchaseSticker(userReferenceId, shopStickerId);

        return ResponseEntity.ok(purchaseStickerResponse);
    }

    @GetMapping("/")
    public ResponseEntity<List<GetPurchaseStickerResponse>> getPurchaseSticker(@RequestAttribute("userReferenceId") String userReferenceId) {

        List<GetPurchaseStickerResponse> getPurchaseStickerResponses = purchaseStickerService.getPurchaseSticker(userReferenceId);

        return ResponseEntity.ok(getPurchaseStickerResponses);
    }
}
