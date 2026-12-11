package OOP;

public class Inheritance {   // НАСЛЕДОВАНИЕ

    /*
    Класс получает поля и методы родителя и может расширить или переопределить их. Наследование задаёт отношение «является» (is-a).
    В Java можно наследовать только один класс (extends), а реализовать — несколько интерфейсов (implements). Все классы наследуются от Object.
     */
    static class Card {
        String cardName;
        String cardSystem;

        Card(String cardName, String cardSystem) {
            this.cardName = cardName;
            this.cardSystem = cardSystem;
        }

        void pay() {
            System.out.println("Card.pay(): базовая оплата картой " + cardName
                    + " (" + cardSystem + ")");
        }

        void info() {
            System.out.println("Карта: " + cardName + ", система: " + cardSystem);
        }
    }

    static class CreditCard extends Card {
        double creditLimit;   // собственное поле наследника
        double debt;          // текущая задолженность

        CreditCard(String cardName, String cardSystem, double creditLimit) {
            super(cardName, cardSystem);   // вызов конструктора родителя
            this.creditLimit = creditLimit;
            this.debt = 0;
        }

        @Override
        void pay() {
            super.pay();                                  // сначала поведение родителя
            System.out.println("CreditCard.pay(): оплата в кредит, лимит "
                    + creditLimit + ", долг " + debt);    // плюс своё поведение
        }

        void repay(double sum) {
            debt -= sum;
            System.out.println("Погашено " + sum + ", долг теперь " + debt);
        }
    }

        public static void main(String[] args) {

            // 1) Наследник имеет всё, что есть у родителя
            CreditCard cc = new CreditCard("Visa Gold", "VISA", 100_000);
            cc.info();          // метод родителя — доступен наследнику
            cc.pay();           // переопределённый метод
            cc.repay(5000);     // собственный метод наследника

            System.out.println("---- полиморфизм ----");

            // 2) Полиморфизм: ссылка типа Card, объект CreditCard
            Card c = new CreditCard("MasterCard", "Mastercard", 50_000);
            c.pay();            // вызовется CreditCard.pay(), а не Card.pay()!

            // 3) Обратное невозможно: у Card нет creditLimit
            // c.repay(100);    // ❌ ошибка компиляции: метода нет в типе Card

    }
}
