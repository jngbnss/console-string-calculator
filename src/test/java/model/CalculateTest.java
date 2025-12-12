package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;


class CalculateTest {

    @Test
    void calculate_success(){
        Calculate calculate = new Calculate("1,2:3");
        assertEquals(6,calculate.calculate());
    }

    @Test
    void input_is_blank_throw_exception(){
        assertThrows(IllegalArgumentException.class,()->new Calculate(" "));
    }

    @Test
    void input_has_invalid_character(){
        assertThrows(IllegalArgumentException.class,()->new Calculate("1,a,2"));

    }

    @Test
    void 커스텀_구분자_계산(){
        Calculate calculate = new Calculate("//;\n1;2;3");
        assertEquals(6,calculate.calculate());
    }

}