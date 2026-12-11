package Singlton;

public class SingletonDemo {

    public static void main(String[] args) {
        System.out.println("=== С проверкой if ===");
        ServiceWithCheck a1 = ServiceWithCheck.getInstance();
        ServiceWithCheck a2 = ServiceWithCheck.getInstance();
        ServiceWithCheck a3 = ServiceWithCheck.getInstance();
        System.out.println("a1 == a2: " + (a1 == a2));
        System.out.println("a2 == a3: " + (a2 == a3));

        System.out.println();
        System.out.println("=== Без проверки if ===");
        ServiceNoCheck b1 = ServiceNoCheck.getInstance();
        ServiceNoCheck b2 = ServiceNoCheck.getInstance();
        ServiceNoCheck b3 = ServiceNoCheck.getInstance();
        System.out.println("b1 == b2: " + (b1 == b2));
        System.out.println("b2 == b3: " + (b2 == b3));

        // new ServiceWithCheck();   // раскомментируй — увидишь ошибку компиляции
    }
}

class ServiceWithCheck {
    private static ServiceWithCheck instance;

    private ServiceWithCheck() {
        System.out.println("ServiceWithCheck создан: " + this);
    }

    public static ServiceWithCheck getInstance() {
        if (instance == null) {
            instance = new ServiceWithCheck();
        }
        return instance;
    }
}

class ServiceNoCheck {
    private static ServiceNoCheck instance;

    private ServiceNoCheck() {
        System.out.println("ServiceNoCheck создан: " + this);
    }

    public static ServiceNoCheck getInstance() {
        instance = new ServiceNoCheck();   // без проверки — каждый раз новый
        return instance;
    }
}
