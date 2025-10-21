package planu.app.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import planu.app.dto.response.purchase_sticker.GetPurchaseStickerResponse;
import planu.app.dto.response.purchase_sticker.PurchaseStickerResponse;
import planu.app.entity.PurchaseSticker;
import planu.app.entity.ShopSticker;
import planu.app.entity.User;
import planu.app.exception.CustomException;
import planu.app.exception.ErrorCode;
import planu.app.repository.PurchaseStickerRepository;
import planu.app.repository.ShopStickerRepository;
import planu.app.repository.UserRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PurchaseStickerService {

    private final PurchaseStickerRepository purchaseStickerRepository;
    private final ShopStickerRepository shopStickerRepository;
    private final UserRepository userRepository;

    @Transactional
    public PurchaseStickerResponse purchaseSticker(String userReferenceId, Long shopStickerId) {
        User user = userRepository.findByUserReferenceId(userReferenceId)
                .orElseThrow(() -> new CustomException(ErrorCode.USER_NOT_FOUND));

        ShopSticker shopSticker = shopStickerRepository.findById(shopStickerId)
                .orElseThrow(() -> new CustomException(ErrorCode.SHOP_STICKER_NOT_FOUND));

        if (user.getStarCandy() < shopSticker.getPrice()) {
            throw new CustomException(ErrorCode.NOT_ENOUGH_STAR_CANDY);
        }

        PurchaseSticker purchaseSticker = PurchaseSticker.of(user.getUserReferenceId(), shopSticker);
        purchaseStickerRepository.save(purchaseSticker);

        user.setStarCandy(user.getStarCandy() - shopSticker.getPrice());
        userRepository.save(user);

        return PurchaseStickerResponse.of(purchaseSticker.getShopSticker().getId());
    }

    @Transactional(readOnly = true)
    public List<GetPurchaseStickerResponse> getPurchaseSticker(String userReferenceId) {
        List<PurchaseSticker> purchaseStickers = purchaseStickerRepository.findByUserReferenceId(userReferenceId);

        return purchaseStickers.stream()
                .map(purchaseSticker -> {
                    ShopSticker shopSticker = purchaseSticker.getShopSticker();
                    return GetPurchaseStickerResponse.of(
                            shopSticker.getId(),
                            shopSticker.getTitle(),
                            shopSticker.getDescription(),
                            shopSticker.getImageUrls(),
                            shopSticker.getPrice(),
                            shopSticker.getTag()
                    );
                })
                .collect(Collectors.toList());
    }
}