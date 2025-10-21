package planu.app.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import planu.app.dto.response.purchase_color.GetPurchaseColorResponse;
import planu.app.dto.response.purchase_color.PurchaseColorResponse;
import planu.app.entity.*;
import planu.app.exception.CustomException;
import planu.app.exception.ErrorCode;
import planu.app.repository.PurchaseColorRepository;
import planu.app.repository.ShopColorRepository;
import planu.app.repository.UserRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PurchaseColorService {

    private final PurchaseColorRepository purchaseColorRepository;
    private final ShopColorRepository shopColorRepository;
    private final UserRepository userRepository;

    @Transactional
    public PurchaseColorResponse purchaseColor(String userReferenceId, Long shopColorId) {
        User user = userRepository.findByUserReferenceId(userReferenceId)
                .orElseThrow(() -> new CustomException(ErrorCode.USER_NOT_FOUND));

        ShopColor shopColor = shopColorRepository.findById(shopColorId)
                .orElseThrow(() -> new CustomException(ErrorCode.SHOP_COLOR_NOT_FOUND));

        if (user.getStarCandy() < shopColor.getPrice()) {
            throw new CustomException(ErrorCode.NOT_ENOUGH_STAR_CANDY);
        }

        PurchaseColor purchaseColor = PurchaseColor.of(user.getUserReferenceId(), shopColor);
        purchaseColorRepository.save(purchaseColor);

        user.setStarCandy(user.getStarCandy() - shopColor.getPrice());
        userRepository.save(user);

        return PurchaseColorResponse.of(purchaseColor.getId());
    }

    @Transactional(readOnly = true)
    public List<GetPurchaseColorResponse> getPurchaseColor(String userReferenceId) {
        List<PurchaseColor> purchaseColors = purchaseColorRepository.findByUserReferenceId(userReferenceId);

        return purchaseColors.stream()
                .map(purchaseColor -> {
                    ShopColor shopColor = purchaseColor.getShopColor();
                    return GetPurchaseColorResponse.of(
                            shopColor.getId(),
                            shopColor.getTitle(),
                            shopColor.getDescription(),
                            shopColor.getColorCodesAsList(),
                            shopColor.getPrice(),
                            shopColor.getTag()
                    );
                })
                .toList();
    }

}