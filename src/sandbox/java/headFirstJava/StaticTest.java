package headFirstJava;

public class StaticTest {

    static int x = 10;

    public static void main(String[] args) {
        StaticTest t1 = new StaticTest();
        StaticTest t2 = new StaticTest();
        StaticTest t3 = new StaticTest();

        StaticTest.x = 20;
        t3.x = 30;
        x = 15;

        System.out.println(t2.x);
        System.out.println(t3.x);
        System.out.println(t2);

        StaticTest t = null;
        System.out.println(t.x);
        System.out.println(t);
    }
}
