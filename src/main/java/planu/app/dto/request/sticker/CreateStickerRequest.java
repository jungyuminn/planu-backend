package planu.app.dto.request.sticker;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record CreateStickerRequest(
        @NotBlank(message = "스티커 이미지 URL이 비어있거나 공백일 수 없습니다.")
        @Schema(description = "스티커 이미지 URL", example = "https://example.com/sticker.png")
        String imageUrl,

        @NotNull(message = "스티커 날짜가 비어있습니다.")
        @Schema(description = "스티커 날짜", example = "2025-03-31")
        LocalDate date
) {}
