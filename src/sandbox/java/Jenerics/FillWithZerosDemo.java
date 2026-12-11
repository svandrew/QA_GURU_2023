package Jenerics;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class FillWithZerosDemo {

    static void fillWithZeros(List<? super Integer> list, int count) {
        for (int i = 0; i < count; i++) {
            list.add(0);   // 0 — это Integer
        }
    }

    public static void main(String[] args) {

        List<Number> ints = new ArrayList<>();
        fillWithZeros(ints, 3);
        System.out.println(ints);

        List<Number> mixed = new ArrayList<>();
        mixed.add(42);                                   // Integer: литерал без суффикса — int
        mixed.add(3.14);                                 // Double: дробный литерал по умолчанию — double
        mixed.add(10_000_000_000L);                      // Long: суффикс L
        mixed.add(1.5657578f);                                 // Float: суффикс f
        mixed.add((short) 7);                            // Short: нужен явный каст
        mixed.add((byte) 8);                             // Byte: нужен явный каст
        mixed.add(new BigInteger("123456789012345678901234567890")); // BigInteger
        mixed.add(new BigDecimal("0.1"));                // BigDecimal: строка, а не double
        fillWithZeros(mixed, 2);        // с вариантом А (List<Integer> list) не скомпилируется
        System.out.println(mixed);

        // ---------------------
        Comparator<Number> byValue = Comparator.comparingDouble(Number::doubleValue);
        // byValue — объект-компаратор с правилом сравнения:
        // приводит оба числа к double (покрывает почти все случаи) и сравнивает их.
        // sort использует byValue как судью: сам решает, какие пары сравнить,
        // и по ответам compare выстраивает элементы списка по возрастанию.


        List<Number> intss = new ArrayList<>(List.of(2.9, 1.9f, 2.8));
        System.out.println("Список intss до сортировки: " + intss);

        intss.sort(byValue);
        System.out.println("Список intss после сортировки: " + intss);

        List<String> l = new ArrayList<>(Arrays.asList("a", "b"));
        l.set(0, "x");
        l.add("c");
        l.add("43");
        l.add(4,"44");

        System.out.println(l);
    }

}
