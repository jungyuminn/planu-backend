package planu.app.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import planu.app.api.ShopColorApiSpecification;
import planu.app.dto.response.shop_color.GetShopColorOrderedBySalesResponse;
import planu.app.dto.response.shop_color.GetShopColorResponse;
import planu.app.service.ShopColorService;

import java.util.List;

@RestController
@RequestMapping("/shop_color")
@RequiredArgsConstructor
public class ShopColorController implements ShopColorApiSpecification {

    private final ShopColorService shopColorService;

    @GetMapping("/")
    public ResponseEntity<List<GetShopColorResponse>> getShopColor(@RequestAttribute("userReferenceId") String userReferenceId) {

        List<GetShopColorResponse> getShopColorResponses = shopColorService.getShopColor();

        return ResponseEntity.ok(getShopColorResponses);
    }

    @GetMapping("/sales")
    public ResponseEntity<List<GetShopColorOrderedBySalesResponse>> getShopColorOrderedBySales(@RequestAttribute("userReferenceId") String userReferenceId) {

        List<GetShopColorOrderedBySalesResponse> getShopColorOrderedBySalesResponses = shopColorService.getShopColorOrderedBySales();

        return ResponseEntity.ok(getShopColorOrderedBySalesResponses);
    }
}
