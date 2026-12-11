package Collections_clasies;

public class PassingToMethod {

    static void change(StringBuilder param) {
        param.append("!");
    }

    static void change1(String param) {
        param = param + "!";
    }

    static String change2(String param) {
        return param + "!";
    }

    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Hi");
        change(sb);
        System.out.println(sb);

        String s1 = "Hi";
        change1(s1);
        System.out.println(s1);

        String s = "Hi";
        s = change2(s);
        System.out.println(s);
    }
}
