package StreamApi;

import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static java.util.Comparator.comparingInt;
import static java.util.stream.Collectors.counting;
import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.mapping;
import static java.util.stream.Collectors.partitioningBy;
import static java.util.stream.Collectors.toList;
import static java.util.stream.Collectors.toMap;

public class StreamApiDemo {

    public static void main(String[] args) {

        List<TestCase> tests = List.of(
                new TestCase("loginOk", "PASSED", 1200, "Victor"),
                new TestCase("loginWrongPass", "FAILED", 800, "andrey"),
                new TestCase("createPoa", "PASSED", 3500, "Ivan"),
                new TestCase("deletePoa", new String("SKIPPED"), 0, "Ivan"),
                new TestCase("getClient", "XXX", 2100, "Maria"),
                new TestCase("updateClient", null, 450, "Maria"),
                new TestCase("searchClient", "PENDING", 950, "Andrey")
        );

//--------- 1 получить список имён всех упавших (FAILED) тестов. ----------

        List<String> listFailed = tests.stream()
                .filter(t -> "FAILED".equals(t.status()))
                //               .filter(t -> t.status().equals("FAILED")) // упадет, если один из объектов будет со статусом NULL
                .map(TestCase::name)
                .collect(toList());

        System.out.println(listFailed);

        //--------- сколько тестов в статусе PASSED ----------

        long countPassed = tests.stream()
                .filter(t -> "PASSED".equals(t.status()))
                .count();

        System.out.println("Сколько тестов в статусе PASSED :" + countPassed);


        // ----------- есть ли хоть один SKIPPED? Все ли тесты длиннее 0 мс? ------
        boolean haveSkipped = tests.stream()
                .anyMatch(t -> "SKIPPED".equals(t.status()));

        System.out.println(haveSkipped);

        boolean allHaveDurationAboveZero = tests.stream()
                .allMatch(t -> t.duration() > 0);

        System.out.println(allHaveDurationAboveZero);

        // -------- получить имена 3 самых долгих тестов, по убыванию длительности. ----

        List<String> mostLongTests = tests.stream()
                .sorted(comparingInt(TestCase::duration).reversed())
                .limit(3)
                .map(TestCase::name)
                .toList();

        System.out.println(mostLongTests);


        // ------ суммарная длительность всех PASSED тестов.  ------

        int sumDuration = tests.stream()
                .filter(t -> "PASSED".equals(t.status()))
                .mapToInt(TestCase::duration).sum();

        System.out.println(sumDuration);

        // --- 6 найти самый быстрый упавший тест. Если упавших нет, вывести "нет упавших", не используя get(). ----

        String minDurationFailedTest = tests.stream()
                .filter(t -> "FAILED".equals(t.status()))
                .min(comparingInt(TestCase::duration))
                .map(TestCase::name)
                //           .get()
                .orElse("нет упавших");

        System.out.println(minDurationFailedTest);

        // --- собрать строку уникальных авторов через запятую в алфавитном порядке. Ожидаемый результат: "Andrey, Ivan, Maria". ----

        String strAuthors = tests.stream()
                .map(TestCase::author)
                .distinct()
                .sorted(String.CASE_INSENSITIVE_ORDER)
                .collect(Collectors.joining(", "));

        System.out.println(strAuthors);

        // --- получить Map<String, Long>, где ключ — статус, а значение — сколько тестов в этом статусе. ---

        Map<String, Long> mapOfStatus = tests.stream()
                .collect(groupingBy(t -> (t.status() == null ? "UNKNOWN" : t.status()), TreeMap::new, counting()));

        System.out.println("получить Map<String, Long>, где ключ — статус, а значение — сколько тестов в этом статусе: " +mapOfStatus);

        // ----  получить Map<String, List<String>>, где ключ — автор, а значение — имена его тестов:
        //
        //"Andrey" → [loginOk, loginWrongPass, searchClient] ------

        Map<String, List<String>> mapByAuthor = tests.stream()
                .collect(groupingBy(t -> t.author().toLowerCase(Locale.ROOT), TreeMap::new, mapping(TestCase::name, toList())));

        System.out.println(mapByAuthor);

        // ----- разделить тесты на «быстрые» (< 1000 мс) и «медленные» одной операцией. ----

        Map<Boolean, List<String>> mapBySpeed = tests.stream()
                .collect(partitioningBy(t -> t.duration() < 1000, mapping(TestCase::name, toList())));

        System.out.println(mapBySpeed);

        // ------ Здесь только предсказание, запускать пока не нужно. ------

        Stream<TestCase> s = tests.stream().filter(t -> {
            System.out.println("проверяю " + t.name());
            return t.duration() > 1000;
        });
        System.out.println("стрим создан");
        System.out.println(s.count());

        // --- в каком порядке выведутся строки? Сколько раз сработает filter? -----
        TestCase found = tests.stream()
                .peek(t -> System.out.println("peek: " + t.name()))
                .filter(t -> "FAILED".equals(t.status()))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Не найден тест со статусом FAILED среди " + tests.size() + " тестов"));

        System.out.println(found);

        String foundName = tests.stream()
                .peek(t -> System.out.println("peek: " + t.name()))
                .filter(t -> "FAILED".equals(t.status()))
                .findFirst()
                .map(TestCase::name)
                .orElse("ничего не найдено");

        System.out.println(foundName);

        // ----- Предскажите, что будет: ---
        /*
         Map<String, String> m = tests.stream()
                .collect(toMap(TestCase::author, TestCase::name));

        // --  Duplicate key Ivan (attempted merging values createPoa and deletePoa)
        // -- toMap не выбирает молча, какой тест оставить: он падает и прямо говорит, на каком ключе случился конфликт.
        System.out.println(m);
        */

        // -- оставить первый элемент ----
        Map<String, String> m1 = tests.stream()
                .collect(toMap(TestCase::author, TestCase::name, (a, b) -> a));
        System.out.println(m1);

        Stream<TestCase> failed = tests.stream().filter(t -> "FAILED".equals(t.status()));
        long count = failed.count();
        System.out.println(count);

        List<TestCase> list = tests.stream()
                .filter(t -> "PASSED".equals(t.status()))
                .toList();

        System.out.println(list);
        long countFailed = list.size();
        System.out.println(countFailed);

        Stream<TestCase> failed1 = tests.stream().filter(t -> "FAILED".equals(t.status()));

        System.out.println(failed1.toList());
    }


//    record TestCase(String name, String status, int duration, String author) {}
//
//    static List<TestCase> tests = List.of(
//            new TestCase("loginOk",        "PASSED",  1200, "Andrey"),
//            new TestCase("loginWrongPass", "FAILED",   800, "Andrey"),
//            new TestCase("createPoa",      "PASSED",  3500, "Ivan"),
//            new TestCase("deletePoa",      "SKIPPED",    0, "Ivan"),
//            new TestCase("getClient",      "FAILED",  2100, "Maria"),
//            new TestCase("updateClient",   "PASSED",   450, "Maria"),
//            new TestCase("searchClient",   "PASSED",   950, "Andrey")
//    );
}
