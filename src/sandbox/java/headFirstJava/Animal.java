package headFirstJava;

public class Animal {
    // нестатическое поле: у каждого объекта своё
    protected String name;
    // статическое поле: одно на весь класс, общее для всех объектов
    static int count = 0;

    public Animal(String name) {
        this.name = name;
        count++;                          // из конструктора доступно и то, и другое
    }

    // НЕстатический метод: есть this, поле name доступно
    void sound() {
        System.out.println(name + ": какой-то звук");
    }

    // НЕстатический метод
    void introduce() {
        System.out.println("Я " + name + ", всего животных: " + count);
    }

    // СТАТИЧЕСКИЙ метод: this нет
    static void info() {
        System.out.println("Класс Animal, создано объектов: " + count);   // OK: статическое поле
        // System.out.println(name);        // ОШИБКА компиляции: non-static field 'name' cannot be referenced from a static context
        // System.out.println(this.name);   // ОШИБКА: 'this' cannot be referenced from a static context
    }

    // статическому методу нужен объект, переданный явно, чтобы добраться до name
    static void printName(Animal animal) {
        System.out.println("Имя: " + animal.name);                     // OK
    }
}

class Dog3 extends Animal {
    public Dog3(String name) {
        super(name);
    }

    @Override
        // переопределение: работает
    void sound() {
        System.out.println(name + ": Гав!");
    }

    // @Override                          // если раскомментировать, будет ошибка компиляции: static не переопределяется
    static void info() {                  // сокрытие (hiding)
        System.out.println("Класс Dog");
    }
}

class Cat3 extends Animal {
    public Cat3(String name) {
        super(name);
    }

    @Override
    void sound() {
        System.out.println(name + ": Мяу!");
    }
}

class Main {
    public static void main(String[] args) {
        Dog3 a1 = new Dog3("Шарик");
        Animal a2 = new Cat3("Мурка");
        Animal a3 = new Animal("Неизвестный");
        System.out.println("--- нестатические: выбор по объекту ---");
        a1.sound();
        a2.sound();
        a3.sound();
        a1.introduce();
        System.out.println("--- статические: выбор по типу переменной/классу ---");
        Animal.info();
        Dog3.info();
        a1.info();                        // IDEA подсветит предупреждение
        System.out.println("--- статический метод + объект ---");
        Animal.printName(a2);
    }
}
