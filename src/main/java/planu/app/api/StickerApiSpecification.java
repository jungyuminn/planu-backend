package planu.app.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import planu.app.dto.request.sticker.CreateStickerRequest;
import planu.app.dto.response.sticker.CreateStickerResponse;
import planu.app.dto.response.sticker.DeleteStickerResponse;
import planu.app.dto.response.sticker.GetStickerResponse;

import java.util.List;

@Tag(name = "스티커 API", description = "사용자 스티커 관리 API")
@RestController
@RequestMapping("/sticker")
public interface StickerApiSpecification {

    @Operation(summary = "스티커 생성", 
            description = "새로운 스티커를 생성합니다.",
            security = @SecurityRequirement(name = "Authorization"))
    @PostMapping("/")
    ResponseEntity<CreateStickerResponse> createSticker(
            @Parameter(hidden = true) @RequestAttribute("userReferenceId") String userReferenceId,
            @Parameter(description = "스티커 생성 정보") @Valid @RequestBody CreateStickerRequest createStickerRequest);

    @Operation(summary = "내 스티커 목록 조회", 
            description = "로그인한 사용자의 스티커 목록을 조회합니다.",
            security = @SecurityRequirement(name = "Authorization"))
    @GetMapping("/")
    ResponseEntity<List<GetStickerResponse>> getSticker(
            @Parameter(hidden = true) @RequestAttribute("userReferenceId") String userReferenceId);

    @Operation(summary = "스티커 삭제", 
            description = "스티커를 삭제합니다.",
            security = @SecurityRequirement(name = "Authorization"))
    @DeleteMapping("/{stickerId}")
    ResponseEntity<DeleteStickerResponse> deleteSticker(
            @Parameter(hidden = true) @RequestAttribute("userReferenceId") String userReferenceId,
            @Parameter(description = "삭제할 스티커 ID") @PathVariable Long stickerId);
}


