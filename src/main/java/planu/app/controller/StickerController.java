package planu.app.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import planu.app.api.StickerApiSpecification;
import planu.app.dto.request.sticker.CreateStickerRequest;
import planu.app.dto.response.sticker.CreateStickerResponse;
import planu.app.dto.response.sticker.DeleteStickerResponse;
import planu.app.dto.response.sticker.GetStickerResponse;
import planu.app.service.StickerService;

import java.util.List;

@RestController
@RequestMapping("/sticker")
@RequiredArgsConstructor
public class StickerController implements StickerApiSpecification {

    private final StickerService stickerService;

    @PostMapping("/")
    public ResponseEntity<CreateStickerResponse> createSticker(@RequestAttribute("userReferenceId") String userReferenceId,
                                                               @Valid @RequestBody CreateStickerRequest createStickerRequest) {

        CreateStickerResponse createStickerResponse = stickerService.createSticker(userReferenceId, createStickerRequest);

        return ResponseEntity.ok(createStickerResponse);
    }

    @GetMapping("/")
    public ResponseEntity<List<GetStickerResponse>> getSticker(@RequestAttribute("userReferenceId") String userReferenceId) {

        List<GetStickerResponse> getStickerResponses = stickerService.getSticker(userReferenceId);

        return ResponseEntity.ok(getStickerResponses);
    }

    @DeleteMapping("/{stickerId}")
    public ResponseEntity<DeleteStickerResponse> deleteSticker(@RequestAttribute("userReferenceId") String userReferenceId,
                                                               @PathVariable Long stickerId) {

        DeleteStickerResponse deleteStickerResponse = stickerService.deleteSticker(userReferenceId, stickerId);

        return ResponseEntity.ok(deleteStickerResponse);
    }
}
