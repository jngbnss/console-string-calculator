package view;

import java.util.Scanner;

public class CalculatorView {
    private final Scanner scanner = new Scanner(System.in);

    // 사용자 입력 받기
    public String getInput() {
        System.out.print("계산할 문자열 입력 (종료는 q): ");
        return scanner.nextLine();
    }

    // 결과 출력
    public void showResult(int result) {
        System.out.println("결과: " + result);
    }

    // 예외 메시지 출력
    public void showError(String message) {
        System.out.println("에러: " + message);
    }
}
