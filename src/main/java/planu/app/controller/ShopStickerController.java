package planu.app.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import planu.app.api.ShopStickerApiSpecification;
import planu.app.dto.response.shop_sticker.GetShopStickerOrderedBySalesResponse;
import planu.app.dto.response.shop_sticker.GetShopStickerResponse;
import planu.app.service.ShopStickerService;

import java.util.List;

@RestController
@RequestMapping("/shop_sticker")
@RequiredArgsConstructor
public class ShopStickerController implements ShopStickerApiSpecification {

    private final ShopStickerService shopStickerService;

    @GetMapping("/")
    public ResponseEntity<List<GetShopStickerResponse>> getShopSticker(@RequestAttribute("userReferenceId") String userReferenceId) {

        List<GetShopStickerResponse> getShopStickerResponses = shopStickerService.getShopSticker();

        return ResponseEntity.ok(getShopStickerResponses);
    }

    @GetMapping("/sales")
    public ResponseEntity<List<GetShopStickerOrderedBySalesResponse>> getShopStickerOrderedBySales(@RequestAttribute("userReferenceId") String userReferenceId) {

        List<GetShopStickerOrderedBySalesResponse> getShopStickerOrderedBySalesResponses = shopStickerService.getShopStickerOrderedBySales();

        return ResponseEntity.ok(getShopStickerOrderedBySalesResponses);
    }
}
