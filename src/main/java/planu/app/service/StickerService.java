package planu.app.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import planu.app.dto.request.sticker.CreateStickerRequest;
import planu.app.dto.response.sticker.CreateStickerResponse;
import planu.app.dto.response.sticker.DeleteStickerResponse;
import planu.app.dto.response.sticker.GetStickerResponse;
import planu.app.entity.Sticker;
import planu.app.exception.CustomException;
import planu.app.exception.ErrorCode;
import planu.app.repository.StickerRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StickerService {

    private final StickerRepository stickerRepository;

    @Transactional
    public CreateStickerResponse createSticker(String userReferenceId, CreateStickerRequest createStickerRequest) {
        String imageUrl = createStickerRequest.imageUrl();
        LocalDate date = createStickerRequest.date();

        Sticker existingSticker = stickerRepository.findByUserReferenceIdAndDate(userReferenceId, date);

        if (existingSticker != null) {
            existingSticker.setImageUrl(imageUrl);
            stickerRepository.save(existingSticker);
            return CreateStickerResponse.of(existingSticker.getId());
        } else {
            Sticker sticker = Sticker.of(userReferenceId, imageUrl, date);
            stickerRepository.save(sticker);
            return CreateStickerResponse.of(sticker.getId());
        }
    }

    @Transactional(readOnly = true)
    public List<GetStickerResponse> getSticker(String userReferenceId) {
        List<Sticker> stickers = stickerRepository.findByUserReferenceId(userReferenceId);

        return stickers.stream()
                .map(sticker -> GetStickerResponse.of(
                        sticker.getId(),
                        sticker.getUserReferenceId(),
                        sticker.getImageUrl(),
                        sticker.getDate()
                ))
                .collect(Collectors.toList());
    }

    @Transactional
    public DeleteStickerResponse deleteSticker(String userReferenceId, Long stickerId) {
        Sticker sticker = stickerRepository.findById(stickerId)
                .orElseThrow(() -> new CustomException(ErrorCode.STICKER_NOT_FOUND));

        if (!sticker.getUserReferenceId().equals(userReferenceId)) {
            throw new CustomException(ErrorCode.TODO_NOT_FOUND_FOR_USER);
        }

        stickerRepository.deleteById(stickerId);

        return DeleteStickerResponse.of(stickerId);
    }
}
