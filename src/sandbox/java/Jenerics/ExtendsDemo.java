package Jenerics;

import java.util.ArrayList;
import java.util.List;

public class ExtendsDemo {

    // Producer Extends, Consumer Super:

        // ? extends Number: список "производит" числа, ИЗ него можно ЧИТАТЬ.
        // Подходят List<Integer>, List<Double>, List<Number>.
        static double sum(List<? extends Number> listToSum) {
            System.out.println(listToSum.get(0));
            double result = 0;
            for (Number n : listToSum) {     // читаем из producer — получаем Number ✅
                result += n.doubleValue();   // любой элемент гарантированно Number
            }
            // listToSum.add(1);             // ОШИБКА: неизвестно, Integer там или Double
            return result;
        }


        // ? super Number: список "потребляет" числа, В него можно ПИСАТЬ.
        // Подходят List<Number> и List<Object>, но НЕ List<Integer>.
        static void fillNumbers(List<? super Number> listToFill) {
            listToFill.add(Integer.valueOf(10));   // Integer — это Number, можно
            listToFill.add(Double.valueOf(2.5));   // Double — это Number, можно
            Object first = listToFill.get(0);      // при чтении гарантирован только Object
            // Number n = listToFill.get(0);       // ОШИБКА: там может быть List<Object>
            System.out.println(listToFill);
            System.out.println("Первый элемент: " + first);
        }
        // ? super Integer: можно писать Integer.
        // Подходят List<Integer>, List<Number>, List<Object>.
        static void fillIntegers(List<? super Integer> listToFill) {
            listToFill.add(1);
            listToFill.add(2);
            listToFill.add(3);
        }
        public static void main(String[] args) {
            List<Integer> intList = new ArrayList<>();
            List<Double> doubleList = new ArrayList<>();
            List<Number> numList = new ArrayList<>();
            List<Object> objList = new ArrayList<>();
            numList.add(Integer.valueOf(1));
            numList.add(Double.valueOf(1.2));
            fillIntegers(intList);      // [1, 2, 3]
            doubleList.add(0.5);
            doubleList.add(1.5);

            // Чтение (extends): все три списка подходят
            System.out.println(sum(intList));     // 6.0
            System.out.println(sum(doubleList));  // 2.0
            System.out.println(sum(numList));     // 2.2



            // Запись (super): только Number и его предки
            fillNumbers(numList);
            fillNumbers(objList);
            // fillNumbers(intList);  // ОШИБКА: Integer не предок Number,
            //                        // в List<Integer> нельзя положить Double
            System.out.println(numList);  // [1, 1.2, 10, 2.5]
            System.out.println(objList);  // [10, 2.5]
        }
    }
