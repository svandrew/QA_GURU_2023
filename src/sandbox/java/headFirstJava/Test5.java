package headFirstJava;

public class Test5 {
    Test5() {
        System.out.println("1 ");
    }

    {
        System.out.println("2 ");
    }
    static {
        System.out.println("3 ");
    }

    public static void main(String[] args) {
        Test5 a = new Test5();
        Test5 b = new Test5();
    }

}
