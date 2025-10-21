package planu.app.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import planu.app.dto.response.shop_color.GetShopColorOrderedBySalesResponse;
import planu.app.dto.response.shop_color.GetShopColorResponse;

import java.util.List;

@Tag(name = "컬러 상점 API", description = "컬러 상점 조회 API")
@RestController
@RequestMapping("/shop_color")
public interface ShopColorApiSpecification {

    @Operation(summary = "컬러 상점 목록 조회", 
            description = "판매 중인 모든 컬러 목록을 조회합니다.",
            security = @SecurityRequirement(name = "Authorization"))
    @GetMapping("/")
    ResponseEntity<List<GetShopColorResponse>> getShopColor(
            @Parameter(hidden = true) @RequestAttribute("userReferenceId") String userReferenceId);

    @Operation(summary = "인기 컬러 목록 조회 (판매량 순)", 
            description = "판매량이 많은 순서대로 컬러 목록을 조회합니다.",
            security = @SecurityRequirement(name = "Authorization"))
    @GetMapping("/sales")
    ResponseEntity<List<GetShopColorOrderedBySalesResponse>> getShopColorOrderedBySales(
            @Parameter(hidden = true) @RequestAttribute("userReferenceId") String userReferenceId);
}


