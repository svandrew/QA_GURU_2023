package headFirstJava;

class Parent {
    Parent() {
        System.out.println("Parent конструктор");
    }

    {
        System.out.println("Parent блок");
    }

    static {
        System.out.println("Parent static");
    }


    static class Child extends Parent {
        Child() {
            System.out.println("Child конструктор");
        }

        {
            System.out.println("Child блок");
        }

        static {
            System.out.println("Child static");
        }

        public static void main(String[] args) {
                new Child();
        }
    }

}

