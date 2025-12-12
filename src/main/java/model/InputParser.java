package model;

public class InputParser {

    private final String input;

    public InputParser(String input) {
        this.input = input;
    }

    public String delimiter(){
        if(!isCustomDelimiter()){
            return"[,:]";
        }
        char custom = input.charAt(2);
        return "["+custom+"]";
    }

    public String numbers(){
        if(!isCustomDelimiter()){
            return input;
        }
        return input.substring(input.indexOf("\n")+1);
    }

    private boolean isCustomDelimiter() {
        return input.startsWith("//");
    }
}
