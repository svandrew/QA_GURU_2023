package Operators;

public class LogicOperatorsDemo {
    // Метод печатает, что его вызвали: так видно, вычислялась ли правая часть
    static boolean check(String name, boolean result) {
        System.out.println("    вызван " + name + " -> " + result);
        return result;
    }
    public static void main(String[] args) {
        boolean t = true;
        boolean f = false;
        // 1. Таблица истинности
        System.out.println("=== 1. Таблица истинности ===");
        System.out.println("true  && true  = " + (t && t)); // true
        System.out.println("true  && false = " + (t && f)); // false
        System.out.println("false && false = " + (f && f)); // false
        System.out.println("true  || false = " + (t || f)); // true
        System.out.println("false || false = " + (f || f)); // false
        // 2. && и &
        System.out.println("\n=== 2. && и & ===");
        System.out.println("f && check(B):");
        boolean r1 = f && check("B", true);  // check НЕ вызовется: false && что угодно = false
        System.out.println("  результат = " + r1);
        System.out.println("f & check(B):");
        boolean r2 = f & check("B", true);   // check вызовется всё равно
        System.out.println("  результат = " + r2);
        // 3. || и |
        System.out.println("\n=== 3. || и | ===");
        System.out.println("t || check(B):");
        boolean r3 = t || check("B", false); // check НЕ вызовется: true || что угодно = true
        System.out.println("  результат = " + r3);
        System.out.println("t | check(B):");
        boolean r4 = t | check("B", false);  // check вызовется
        System.out.println("  результат = " + r4);
        // 4. Где это важно: защита от NullPointerException
        System.out.println("\n=== 4. Проверка на null ===");
        String s = null;
        if (s != null && s.length() > 3) {   // безопасно: length() не вызовется
            System.out.println("длинная строка");
        } else {
            System.out.println("строка null или короткая, ошибки нет");
        }
        // if (s != null & s.length() > 3) { } // NullPointerException: length() вызовется у null
        // 5. Побочные эффекты (i++)
        System.out.println("\n=== 5. Побочные эффекты ===");
        int i = 0;
        if (f && i++ > 0) { }
        System.out.println("после f && i++ : i = " + i); // 0, i++ не выполнился
        if (f & i++ > 0) { }
        System.out.println("после f & i++  : i = " + i); // 1, i++ выполнился
        // 6. С числами & и | работают побитово
        System.out.println("\n=== 6. Побитовые & и | ===");
        int a = 6; // 110
        int b = 3; // 011
        System.out.println("6 & 3 = " + (a & b)); // 010 = 2
        System.out.println("6 | 3 = " + (a | b)); // 111 = 7
        // int c = a && b; // не скомпилируется: && и || работают только с boolean
    }
}