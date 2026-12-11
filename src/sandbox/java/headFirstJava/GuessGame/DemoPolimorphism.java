package headFirstJava.GuessGame;

public class DemoPolimorphism {


    public static class Parent {

       void show() {   //  если сделать метод static, то переопределения не будет, будет СКРЫТИЕ
            System.out.println("Parent");
        }

    }

    static class Child extends Parent {
 //       @Override
         void show() {   //  если сделать метод static, то переопределения не будет, будет СКРЫТИЕ
            System.out.println("Child");
        }
    }

        public static void main(String[] args) {
            Parent obj = new Child();
            obj.show();
        }
    }