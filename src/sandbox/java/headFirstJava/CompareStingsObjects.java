package headFirstJava;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class CompareStingsObjects {

    static class User {
        String name;

        User(String name) {
            this.name = name;
        }

//        @Override
//        public boolean equals(Object obj) {
//            if (this == obj) return true;                    // тот же объект, можно не проверять
//            if (obj == null) return false;                   // защита от NPE
//            if (getClass() != obj.getClass()) return false;  // защита от ClassCastException
//            User other = (User) obj;
////            return Objects.equals(name, other.name);         // сравниваем поля
//            return name.equals(other.name);         // сравниваем поля
//        }

        @Override
        public int hashCode() {
            return Objects.hash(name);                 // номер ящика считается из name
        }
    }


    public static void main(String[] args) {
        User u1 = new User("Ann");
        User u2 = new User("Ann");
        User u3 = u1;

        // сравниваются ССЫЛКИ, не объекты
        System.out.println(u1.equals(u2));
        System.out.println(u1.equals(u3));

        System.out.println(u1.hashCode());
        System.out.println(u2.hashCode());
        System.out.println(u3.hashCode());


        Set<User> set = new HashSet<>();
        set.add(u1);

//        System.out.println("try to add: " + set.add(u2));
        System.out.println(set);
        System.out.println(set.contains(u2));
        u1.name = "Pit";
        System.out.println(set.contains(u1));
        System.out.println(set.stream().toList().get(0).name);
        System.out.println(set.size());
    }
}