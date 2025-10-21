package planu.app.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import planu.app.dto.response.shop_color.GetShopColorResponse;
import planu.app.dto.response.shop_color.GetShopColorOrderedBySalesResponse;
import planu.app.entity.*;
import planu.app.repository.*;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ShopColorService {

    private final ShopColorRepository shopColorRepository;
    private final PurchaseColorRepository purchaseColorRepository;

    @Transactional(readOnly = true)
    public List<GetShopColorResponse> getShopColor() {
        List<ShopColor> shopColors = shopColorRepository.findAll();

        return shopColors.stream()
                .map(shopColor -> GetShopColorResponse.of(
                        shopColor.getId(),
                        shopColor.getTitle(),
                        shopColor.getDescription(),
                        shopColor.getColorCodesAsList(),
                        shopColor.getPrice(),
                        shopColor.getTag()
                ))
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<GetShopColorOrderedBySalesResponse> getShopColorOrderedBySales() {
        List<Object[]> results = purchaseColorRepository.findShopColorOrderedBySales();

        return results.stream()
                .map(result -> {
                    ShopColor shopColor = (ShopColor) result[0];
                    Long purchaseColorCount = (Long) result[1];

                    return GetShopColorOrderedBySalesResponse.of(
                            shopColor.getId(),
                            shopColor.getTitle(),
                            shopColor.getDescription(),
                            shopColor.getColorCodesAsList(),
                            shopColor.getPrice(),
                            shopColor.getTag(),
                            purchaseColorCount
                    );
                })
                .collect(Collectors.toList());
    }

}
