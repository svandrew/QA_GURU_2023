package streams;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;
import static org.assertj.core.api.Assertions.within;


public class OrdersResponseTest {

    record Order(String number, String status, int sum, String city) {
    }

    List<Order> orders = List.of(
            new Order("A-100", "NEW", 5000, "Moscow"),
            new Order("A-101", "NEW", 1200, "Kazan"),
            new Order("A-102", "CANCELLED", 300, "Moscow"),
            new Order("A-103", "NEW", 7800, "Sochi"),
            new Order("A-104", "NEW", 950, "Kazan")
    );

    record OrderDetails(String id, String number, String status, int sum, LocalDateTime createdAt) {
    }

    @Test
    void orderA103HasCorrectSum() {
        int expectedSum = 7800;
        String orderNumber = "A-103";

        // стрим
        Order order103 = orders.stream()
                .filter(o -> orderNumber.equals(o.number()))
                .findFirst()
                .orElseThrow();
        assertThat(order103.sum()).isEqualTo(expectedSum);

// AssertJ
        assertThat(orders)
                .filteredOn(Order::number, orderNumber)
                .as("Список записей должен содержать запись %s в одном экземпляре", orderNumber)
                //            .singleElement()
                .as("Сумма заказа %s", orderNumber)
                //        .returns(expectedSum, Order::sum)
                .hasSize(1)
                .allSatisfy(o -> {
                    assertThat(o.sum()).isPositive();
                })
        //             .satisfies(o ->
//                    assertThat(o.sum()).isGreaterThan(1))
        ;
    }

    @Test
    void allOrdersAreValid() {
        //      List<Order> empty = List.of();
        //      assertThat(orders)
        assertThat(orders)
                .as("Ответ должен содержать заказы")
                .isNotEmpty()
                .as("поля записей должны соответствовать требованиям")
                .allSatisfy(o -> {
                    assertThat(o.number()).inUnicode().startsWith("A-");
                    assertThat(o.sum()).isPositive();
                });
    }

    @Test
    void ordersHaveExpectedNumbersAndStatuses() {
        assertThat(orders)
                .extracting(Order::number, Order::status)
                //         .contains( // проверяет что  элементы присутствуют и могут быть другие
                //         .containsExactly( // проверяет что элементы присутствуют
                .containsExactlyInAnyOrder( // проверяет что все элементы присутствуют, порядок не важен
                        tuple("A-100", "NEW"),
                        tuple("A-101", "NEW"),
                        tuple("A-102", "CANCELLED"),
                        tuple("A-103", "NEW"),
                        tuple("A-104", "NEW")
                );
    }

    @Test
    void createdOrderMatchesExpected() {
        OrderDetails expected = new OrderDetails(null, "A-200", "NEW", 3000, null);

        OrderDetails actual = new OrderDetails(UUID.randomUUID().toString(), "A-200", "NEW", 3000, LocalDateTime.now());

        assertThat(actual)
                .usingRecursiveComparison()
                .ignoringFields("createdAt", "id")
                .isEqualTo(expected)
        ;

        assertThat(actual.id())
                .as("id созданного заказа должен быть заполнен")
                .isNotBlank();
        assertThat(actual.createdAt())
                .as("Время создания заказа должно отличаться от текущего не больше чем на минуту")
                .isCloseTo(LocalDateTime.now(), within(1, ChronoUnit.MINUTES))
                ;
    }
}
