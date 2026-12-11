package JavaForTestEngeneer;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;


public class TestCalc {
    private Calc c;

    @BeforeEach
    void beforeEach() {
        c = new Calc();
    }

    @Test
    void checkAddWithAboveZero() {
        //     Calc c = new Calc();

        int responce = c.add(2, 6);


        // -------
//        if (7 != responce){
//            fail("не верная сумма");
//        }

        // ------
//        assertTrue(responce == 7);
//
//        // ------
//        assertTrue(responce == 7, "верно");
//
//        // ------
//        assertEquals(8, responce, "не верно");

        // ---- мягкая проверка всех значений
        assertAll(
                () -> assertEquals(7, responce, "сумма"),
                () -> assertTrue(responce > 100, "положительное"),
                () -> assertEquals(2, c.div(8, 4))
        );
    }

    @Test
    void checkDivToZeroException() {
        assertThrows(ArithmeticException.class, () -> Calc.div(2, 0));
    }
}
