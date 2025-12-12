package controller;

import model.Calculator;
import view.CalculatorView;

public class CalculatorController {
    private final CalculatorView view = new CalculatorView();

    public void run() {
        while (true) {
            String input = view.getInput();

            // 종료 조건
            if ("q".equalsIgnoreCase(input)) {
                System.out.println("프로그램을 종료합니다.");
                break;
            }

            try {
                Calculator calculator = new Calculator(input);
                int result = calculator.calculate();
                view.showResult(result);
            } catch (IllegalArgumentException e) {
                view.showError(e.getMessage());
            }
        }
    }
}
