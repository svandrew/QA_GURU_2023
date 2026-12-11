package Singlton;

public class RecursionDemo {

    static int counter = 0;

    // ---- блок кода, который запускается всегда при вызове new
    {
        counter++;
        if (counter % 1000 == 0) {
            System.out.println("Создано объектов: " + counter);
        }
    }

    // НЕ static: у каждого объекта своё поле,
    // и при создании объекта сразу создаётся ещё один такой же
    RecursionDemo inner = new RecursionDemo();

    private RecursionDemo() {
        counter++;
        if (counter % 1000 == 0) {
            System.out.println("Создано объектов: " + counter);
        }
    }

    public static void main(String[] args) {
        System.out.println("Создаём первый объект...");
        new RecursionDemo();
        System.out.println("Эта строка выведется?");
    }
}
