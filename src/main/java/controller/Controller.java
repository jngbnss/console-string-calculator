//package controller;
//
//import static validate.InputValidate.inputValidate;
//
//import camp.nextstep.edu.missionutils.Console;
//import model.Calculate;
//import view.OutputView;
//
//public class Controller {
//    OutputView outputView = new OutputView();
//    Calculate calculate = new Calculate();
//
//    public void run(){
//        //1. 문자열 입력받기
//        String input = handleInput();
//
//        //2. 문자열 검증하기
//        if(inputValidate(input)){
//            //3. 문자열 계산하기
//            int result = calculate.calculating(input);
//            //4. 출력하기
//            outputView.printResult(result);
//        }
//
//    }
//    private String handleInput(){
//        outputView.printInputMessage(); // 덧셈할 문자열을 입력해 주세요.
//        return Console.readLine();
//    }
//}
