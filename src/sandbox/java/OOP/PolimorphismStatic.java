package OOP;

public class PolimorphismStatic {

    static class Card {
        String cardName;

        Card(String cardName) {
            this.cardName = cardName;
        }

        void pay() {
            System.out.println("Card.pay(): обычная оплата " + cardName);
        }
    }

    static class CreditCard extends Card {
        CreditCard(String cardName) {
            super(cardName);
        }

        @Override
        void pay() {
            System.out.println("CreditCard.pay(): оплата в кредит " + cardName);
        }
    }

    static class DebitCard extends Card {
        DebitCard(String cardName) {
            super(cardName);
        }

        @Override
        void pay() {
            System.out.println("DebitCard.pay(): оплата с дебета " + cardName);
        }
    }

    static class PaymentService {

        // одно имя, разные параметры
        void pay(Card card) {
            System.out.println("pay(Card): оплата картой");
            card.pay();
        }

        void pay(Card card, double sum) {
            System.out.println("pay(Card, double): оплата на сумму " + sum);
            card.pay();
        }

        void pay(String cardNumber) {
            System.out.println("pay(String): оплата по номеру " + cardNumber);
        }

        void pay(int amountInCents) {
            System.out.println("pay(int): оплата на " + amountInCents + " центов");
        }

        void pay(CreditCard card){
            System.out.println("pay(CreditCard): оплата с кредитной карты ");
        }
    }

    public static void main(String[] args) {
        PaymentService service = new PaymentService();
        Card card = new CreditCard("Visa Gold");
        CreditCard cc = new CreditCard("Credit Card CC");

        service.pay(card);              // → pay(Card)
        service.pay(card, 5000.0);      // → pay(Card, double)
        service.pay("4276-****-****-1234"); // → pay(String)
        service.pay(150_00);            // → pay(int)
        service.pay(cc);
    }
}
