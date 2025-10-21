package planu.app.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import planu.app.dto.response.shop_sticker.GetShopStickerOrderedBySalesResponse;
import planu.app.dto.response.shop_sticker.GetShopStickerResponse;

import java.util.List;

@Tag(name = "스티커 상점 API", description = "스티커 상점 조회 API")
@RestController
@RequestMapping("/shop_sticker")
public interface ShopStickerApiSpecification {

    @Operation(summary = "스티커 상점 목록 조회", 
            description = "판매 중인 모든 스티커 목록을 조회합니다.",
            security = @SecurityRequirement(name = "Authorization"))
    @GetMapping("/")
    ResponseEntity<List<GetShopStickerResponse>> getShopSticker(
            @Parameter(hidden = true) @RequestAttribute("userReferenceId") String userReferenceId);

    @Operation(summary = "인기 스티커 목록 조회 (판매량 순)", 
            description = "판매량이 많은 순서대로 스티커 목록을 조회합니다.",
            security = @SecurityRequirement(name = "Authorization"))
    @GetMapping("/sales")
    ResponseEntity<List<GetShopStickerOrderedBySalesResponse>> getShopStickerOrderedBySales(
            @Parameter(hidden = true) @RequestAttribute("userReferenceId") String userReferenceId);
}


