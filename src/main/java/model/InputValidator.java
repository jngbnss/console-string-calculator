package model;

import java.util.regex.Pattern;

public class InputValidator {

    public static void validate(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException(ErrorMessage.EMPTY_INPUT.message());
        }

        if (!isCustomDelimiter(input)) {
            validateDefault(input);
            return;
        }

        validateCustom(input);
    }

    private static boolean isCustomDelimiter(String input) {
        return input.startsWith("//");
    }

    private static void validateDefault(String input) {
        if (!input.matches("[0-9,:]+")) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_DEFAULT_INPUT.message());
        }
    }

    private static void validateCustom(String input) {
        if (!input.contains("\n")) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_CUSTOM_FORMAT.message());
        }

        char custom = input.charAt(2);
        String numbers = input.substring(input.indexOf("\n") + 1);

        String regex = "[0-9" + Pattern.quote(String.valueOf(custom)) + "]+";
        if (!numbers.matches(regex)) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_CUSTOM_CONTENT.message());
        }
    }
}
