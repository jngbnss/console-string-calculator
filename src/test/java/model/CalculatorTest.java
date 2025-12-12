package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;


class CalculatorTest {

    @Test
    void calculate_success(){
        Calculator calculator = new Calculator("1,2:3");
        assertEquals(6, calculator.calculate());
    }

    @Test
    void input_is_blank_throw_exception(){
        assertThrows(IllegalArgumentException.class,()->new Calculator(" "));
    }

    @Test
    void input_has_invalid_character(){
        assertThrows(IllegalArgumentException.class,()->new Calculator("1,a,2"));

    }

    @Test
    void 커스텀_구분자_계산(){
        Calculator calculator = new Calculator("//;\n1;2;3");
        assertEquals(6, calculator.calculate());
    }

}