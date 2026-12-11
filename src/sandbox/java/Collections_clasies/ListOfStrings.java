package Collections_clasies;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.SocketHandler;

public class ListOfStrings {

    public static void main(String[] args) {
//        List<StringBuilder> names = new ArrayList<>(List.of(new StringBuilder("A"), new StringBuilder("B")));
//        System.out.println(names);
//        List<StringBuilder> copy = new ArrayList<>(names);
//        System.out.println(copy);
//        System.out.println(names.equals(copy));
//        names.get(0).append("!");
//        System.out.println(names.size());
//        System.out.println(names);
//        copy.get(1).append("!");
//        System.out.println(copy);
//        System.out.println(names);

//        List<String> names = new ArrayList<>(List.of("A", "B"));
//        List<String> copy = new ArrayList<>(names);
//
//        System.out.println(names.size());
//        System.out.println(copy.size());
//
//        System.out.println(names.equals(copy));
//        names.add("C");
//        System.out.println(copy);
//        System.out.println(names);


        List<String> names = List.of("A", "B");
        List<String> copy = new ArrayList<>(names);

        System.out.println(names.size());
        System.out.println(copy.size());

        System.out.println(names.equals(copy));
        names.add("C");  // код скомпилируется, но будет ошибка UnsupportedOperationException
        System.out.println(copy);
        System.out.println(names);

//        List<StringBuilder> names = new ArrayList<>(List.of(new StringBuilder("A")));
//        List<StringBuilder> copy = new ArrayList<>(names);
//        // names.get(0).append("!"); // идем в объект StringBuilder("A") и меняем его - дополняя "!"
//        names.add(0, new StringBuilder("B"));

//        System.out.println(names);
//        System.out.println(copy);
    }
}
