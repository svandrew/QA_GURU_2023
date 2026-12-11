package Operators;

public class BitwiseDemo {

    public static void main(String[] args) {
        int a = 6;
        int b = 3;

        System.out.println("a     = " + bin(a) + " = " + a);
        System.out.println("b     = " + bin(b) + " = " + b);
        System.out.println("a & b = " + bin(a & b) + " = " + (a & b)); // 2
        System.out.println("a | b = " + bin(a | b) + " = " + (a | b)); // 7
        System.out.println("a ^ b = " + bin(a ^ b) + " = " + (a ^ b)); // 5

        // Практика: проверка на чётность
        // У чётного числа последний бит всегда 0
        int n = 7;
        if ((n & 1) == 0) {
            System.out.println(n + " чётное");
        } else {
            System.out.println(n + " нечётное"); // 111 & 001 = 001
        }
    }

    // Показывает число в двоичном виде, дополняя нулями до 4 знаков
    static String bin(int x) {
        return String.format("%4s", Integer.toBinaryString(x)).replace(' ', '0');
    }
}

