package model;

// 도메인의 핵심 계산 담당
public class Calculator {
    private final InputParser parser;

    public Calculator(String input) {
        InputValidator.validate(input); // 검증 완전 분리
        this.parser = new InputParser(input);
    }



    public int calculate() {
//        String delimiter = getDelimiter();
//        String numbers = getNumbers();
//        String[] tokens = numbers.split(delimiter);
        String[] tokens  = parser.numbers().split(parser.delimiter());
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

