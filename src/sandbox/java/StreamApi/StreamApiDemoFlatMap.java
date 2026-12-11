package StreamApi;

import java.util.List;
import java.util.stream.Stream;

public class StreamApiDemoFlatMap {

    public static void main(String[] args) {


        // ----  получить все тесты из всех сьютов одним списком, а потом, например, найти упавшие. ---
        List<String> failedList = suites.stream()
                .flatMap(s -> s.tests().stream())
                .filter(t -> "FAILED".equals(t.status()))
                .map(TestCase::name)
                .toList();

        System.out.println(failedList);

        //----------------
        Stream<String> names = suites.stream().map(Suite::name);
        System.out.println(names);
        //---------------

        // ----- Получите имена сьютов, в которых есть хотя бы один упавший тест. Ожидаемый результат: [Auth, Client].--
        List<String> list = suites.stream()
                .filter(s -> s.tests().stream().anyMatch(t -> "FAILED".equals(t.status())))
                .map(Suite::name)
                .toList();

        System.out.println(list);

        // ---- Получите упавшие тесты вместе с именем сьюта ----
        List<String> list2 = suites.stream()
                .flatMap(s -> s.tests().stream()
                        .filter(t -> "PASSED".equals(t.status()))
                        .map(t -> s.name() + ":" + t.name()))
                .toList();

        System.out.println(list2);
    }


    record Suite(String name, List<TestCase> tests) {
    }

    static List<Suite> suites = List.of(
            new Suite("Auth", List.of(
                    new TestCase("loginOk", "PASSED", 1200, "Andrey"),
                    new TestCase("loginWrongPass", "FAILED", 800, "Andrey"))),
            new Suite("Poa", List.of(
                    new TestCase("createPoa", "PASSED", 3500, "Ivan"),
                    new TestCase("deletePoa", "SKIPPED", 0, "Ivan"))),
            new Suite("Client", List.of(
                    new TestCase("getClient", "FAILED", 2100, "Maria"),
                    new TestCase("updateClient", "PASSED", 450, "Maria"),
                    new TestCase("searchClient", "PASSED", 950, "Andrey")))
    );
}
