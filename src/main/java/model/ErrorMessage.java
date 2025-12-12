package model;

public enum ErrorMessage {
    EMPTY_INPUT("입력은 비어있을 수 없습니다."),
    INVALID_DEFAULT_INPUT("입력은 숫자와 ',', ':'만 포함해야 합니다."),
    INVALID_CUSTOM_FORMAT("커스텀 구분자 형식이 잘못되었습니다. //구분자\\n숫자 형식을 따라야 합니다."),
    INVALID_CUSTOM_CONTENT("커스텀 구분자 입력이 잘못되었습니다. 숫자와 구분자만 사용하세요.");

    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String message() {
        return message;
    }
}
