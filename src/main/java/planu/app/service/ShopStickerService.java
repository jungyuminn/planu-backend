package planu.app.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import planu.app.dto.response.shop_sticker.GetShopStickerOrderedBySalesResponse;
import planu.app.dto.response.shop_sticker.GetShopStickerResponse;
import planu.app.entity.ShopSticker;
import planu.app.repository.PurchaseStickerRepository;
import planu.app.repository.ShopStickerRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ShopStickerService {

    private final ShopStickerRepository shopStickerRepository;
    private final PurchaseStickerRepository purchaseStickerRepository;

    @Transactional(readOnly = true)
    public List<GetShopStickerResponse> getShopSticker() {
        List<ShopSticker> shopStickers = shopStickerRepository.findAll();

        return shopStickers.stream()
                .map(shopSticker -> GetShopStickerResponse.of(
                        shopSticker.getId(),
                        shopSticker.getTitle(),
                        shopSticker.getDescription(),
                        shopSticker.getImageUrls(),
                        shopSticker.getPrice(),
                        shopSticker.getTag()
                ))
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<GetShopStickerOrderedBySalesResponse> getShopStickerOrderedBySales() {
        List<Object[]> results = purchaseStickerRepository.findShopStickerOrderedBySales();

        return results.stream()
                .map(result -> {
                    ShopSticker shopSticker = (ShopSticker) result[0];
                    Long purchaseStickerCount = (Long) result[1];

                    return GetShopStickerOrderedBySalesResponse.of(
                            shopSticker.getId(),
                            shopSticker.getTitle(),
                            shopSticker.getDescription(),
                            shopSticker.getImageUrls(),
                            shopSticker.getPrice(),
                            shopSticker.getTag(),
                            purchaseStickerCount
                    );
                })
                .collect(Collectors.toList());
    }
}