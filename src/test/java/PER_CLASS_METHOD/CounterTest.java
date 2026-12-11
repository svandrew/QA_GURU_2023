package PER_CLASS_METHOD;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import static org.junit.jupiter.api.TestInstance.Lifecycle.PER_CLASS;
import static org.junit.jupiter.api.TestInstance.Lifecycle.PER_METHOD;


@TestInstance(PER_CLASS)
class CounterTest {

    int counter = 0;

    CounterTest() {
        System.out.println("Создан новый объект CounterTest");
    }

    @Test
    void first() {
        counter++;
        System.out.println("first: " + counter);
    }

    @Test
    void second() {
        counter++;
        System.out.println("second: " + counter);
    }
}
