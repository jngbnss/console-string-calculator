package model;

public class Calculate {
    // 아니지 이렇게 하면 안되고
    // 필드랑 검증 메서드랑 계산 메서드가 달라야하지
    private final String input;

    public Calculate(String input) {
        validate(input);
        this.input = input;
    } //일단 생성자로 받아올건데 어떻게 하지?

    private void validate(String input) {
        //비어있는 경우
        if (input == null || input.isBlank()) { // 널이나 블랭크가 똑같은거아닌가?
            throw new IllegalArgumentException("입력은 비어있을 수 없습니다.");
        }
        if (!input.matches("[0-9,:]+")) { // 이건 무슨뜻이지?
            throw new IllegalArgumentException("입력은 숫자와 ',', ':'만 포함해야 합니다.");
            //, 나 : 가 아닌 경우
            // 숫자가 없는 경우?
        }
    }

    public int calculate() {
        String[] tokens = input.split("[,:]");
        int result = 0;
        for (String token : tokens) {
            result += Integer.parseInt(token);
        }
        return result;
    }
}


    /*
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
    */

