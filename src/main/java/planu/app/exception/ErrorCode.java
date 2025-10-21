package planu.app.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public enum ErrorCode {
    /* System Exception */
    RUNTIME_EXCEPTION(HttpStatus.BAD_REQUEST, "E0001", "Runtime exception occurred"),
    INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "E0002", "Internal server error"),

    /* 401 Unauthorized */
    AUTHENTICATION_REQUIRED(HttpStatus.UNAUTHORIZED, "AUTH-001", "로그인이 필요합니다"),

    /* USER */
    USER_NOT_FOUND(HttpStatus.NOT_FOUND, "USER-001", "사용자를 찾을 수 없습니다."),

    /* STAR_CANDY */
    NOT_ENOUGH_STAR_CANDY(HttpStatus.BAD_REQUEST, "STAR_CANDY-001", "별사탕이 부족합니다."),

    /* CATEGORY */
    CATEGORY_NOT_FOUND(HttpStatus.NOT_FOUND, "CATEGORY-001", "카테고리 아이디를 찾을 수 없습니다"),
    CATEGORY_NOT_FOUND_FOR_USER(HttpStatus.NOT_FOUND, "CATEGORY-002", "해당 사용자가 보유한 카테고리가 아닙니다."),

    /* TODO */
    TODO_NOT_FOUND(HttpStatus.NOT_FOUND, "TODO-001", "할 일을 찾을 수 없습니다"),
    TODO_NOT_FOUND_FOR_USER(HttpStatus.NOT_FOUND, "TODO-002", "해당 사용자가 보유한 할 일이 아닙니다."),

    /* TODO_SOMEDAY */
    TODO_SOMEDAY_NOT_FOUND(HttpStatus.NOT_FOUND, "TODO_SOMEDAY-001", "언젠가 할 일을 찾을 수 없습니다"),
    TODO_SOMEDAY_NOT_FOUND_FOR_USER(HttpStatus.NOT_FOUND, "TODO_SOMEDAY-002", "해당 사용자가 보유한 언젠가 할 일이 아닙니다."),

    /* STICKER */
    STICKER_NOT_FOUND(HttpStatus.NOT_FOUND, "STICKER-001", "스티커를 찾을 수 없습니다"),
    STICKER_NOT_FOUND_FOR_USER(HttpStatus.NOT_FOUND, "STICKER-002", "해당 사용자가 보유한 스티커가 아닙니다."),

    /* SHOP_COLOR */
    SHOP_COLOR_NOT_FOUND(HttpStatus.NOT_FOUND, "SHOP_COLOR-001", "상점에서 해당 색상을 찾을 수 없습니다"),
    
    /* SHOP_STICKER */
    SHOP_STICKER_NOT_FOUND(HttpStatus.NOT_FOUND, "SHOP_STICKER-001", "상점에서 해당 스티커를 찾을 수 없습니다"),

    /* COUPON */
    COUPON_NOT_FOUND(HttpStatus.NOT_FOUND, "COUPON-001", "쿠폰을 찾을 수 없습니다."),
    COUPON_EXPIRED(HttpStatus.NOT_FOUND, "COUPON-002", "이미 만료된 쿠폰입니다."),

    /* COUPON_USAGE */
    COUPON_ALREADY_USED(HttpStatus.NOT_FOUND, "COUPON-USAGE-001", "이미 사용한 쿠폰입니다.");

    private final HttpStatus status;
    private final String code;
    private final String message;

    ErrorCode(HttpStatus status, String code, String message) {
        this.status = status;
        this.code = code;
        this.message = message;
    }
}
