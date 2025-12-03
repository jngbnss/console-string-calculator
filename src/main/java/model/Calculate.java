package model;

public class Calculate {

    public int calculating(String input) {
        int result = 0;
        int temp = 0;

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);

            // 숫자면 자리수 누적
            if (Character.isDigit(ch)) {
                temp = temp * 10 + (ch - '0');
            }

            // '+' 이거나 마지막 문자면 temp 누적
            if (ch == ',' ||ch == ':' ||i == input.length() - 1) {
                result += temp;
                temp = 0;
            }
        }

        return result;
    }
}
