package Jenerics;

import java.util.ArrayList;
import java.util.List;

public class CopyFromTo {
    static void copy(List<? extends Number> src, List<? super Number> dest) {

        //     // Producer Extends, Consumer Super:

        for (Number n : src) {  // читаем из producer — получаем Number
            dest.add(n);        // пишем в consumer — он принимает Number
        }
    }

    // Пробуем вызвать:
    public static void main(String[] args) {


        List<Integer> ints = List.of(1, 2, 3);
        List<Object> objects = new ArrayList<>();

        copy(ints, objects);  // ❌ ОШИБКА: List<Integer> — это не List<Number>,
        //            List<Object> — тоже не List<Number>

        System.out.println(objects);
    }
}
