package OOP;

public class PolymorphismDinamic { // runtime,  полиморфизм — это переопределение, @Override.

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


    public static void main(String[] args) {
        // Ссылка типа Card, объекты — разные
        Card[] cards = {
                new CreditCard("Visa Gold"),
                new DebitCard("Maestro"),
                new Card("Generic")
        };

        for (Card card : cards) {
            card.pay();   // ⬅ вызывается реализация ФАКТИЧЕСКОГО объекта
        }

    }
}
