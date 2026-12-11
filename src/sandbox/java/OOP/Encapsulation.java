package OOP;

import java.math.BigDecimal;

import static java.math.BigDecimal.valueOf;

public class Encapsulation {
    private BigDecimal balance = BigDecimal.ZERO;          // скрыто

    /*
    Объект хранит данные и поведение вместе и скрывает внутреннее состояние. Снаружи с ним работают только через методы.
    Механизмы в Java: модификаторы доступа (private, protected, package-private, public), геттеры и сеттеры с проверками.
     */
    public void deposit(BigDecimal sum) { // контролируемый доступ
        if (sum.signum() <= 0) throw new IllegalArgumentException();
        balance = balance.add(sum);
    }

    public static void main (String[] args){
        Encapsulation acc = new Encapsulation();
        System.out.println(acc.balance);

        acc.deposit(new BigDecimal(1));
        acc.deposit(BigDecimal.valueOf(3));

        System.out.println(acc.balance);

    }
}
