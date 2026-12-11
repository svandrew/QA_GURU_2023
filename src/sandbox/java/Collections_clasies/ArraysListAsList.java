package Collections_clasies;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class ArraysListAsList {

    public static void main(String[] args) {

        List<String> l = Arrays.asList("a", "b");
        l.set(0, "x");   // ✅ работает, причём меняет и исходный массив
        //  l.add("c");      // ❌ UnsupportedOperationException
        System.out.println(l);

        int[] nums = {1, 2, 3};
        float[] floats = {1, 2, 3};
        System.out.println("floats: " + Arrays.toString(floats));
        System.out.println("num содержит: " + Arrays.toString(nums) + ", его размер: " + nums.length);
        System.out.println("num содержит: " + Arrays.toString(nums) + ", его размер: " + nums.length);
        int st = Arrays.asList(nums).size();   // 1, а не 3! Получится List<int[]>
        System.out.println("размер nums: " + st);

        int[] arr = {1, 2, 3};
        System.out.println(arr.length);      // 3

        List<Integer> listOfDigits = List.of(1, 2, 3);
        System.out.println(listOfDigits.size());     // 3

        String str = "abc";
        System.out.println(str.length());      // 3

        List<String> list = new ArrayList<>(Arrays.asList("rewqtwt", "", "turutry", ""));
        System.out.println(list);
//        for (String s : list) {
//            if (s.isEmpty()) list.remove(s);   // ❌ CME (ConcurrentModificationException )
//            System.out.println(s);
//        }
        list.removeIf(String::isEmpty);        // ✅
// или явный Iterator и it.remove()
        System.out.println(list);

        List<String> list1 = new ArrayList<>(Arrays.asList("rewqtwt", "", "turutry", ""));
        Iterator<String> it = list1.iterator();
        while (it.hasNext()) {
            String s = it.next();            // сначала next()...
            if (s.isEmpty()) {
                it.remove();                 // ...потом remove(): итератор знает об удалении
            }
        }
        System.out.println("iterator:  " + list);

        System.out.println(Arrays.toString(new String [] {"a", "b"}));
        System.out.println(Arrays.deepToString(new String [] [] {{"a", "b"}, {"a", "b"}}));

        Object[] arrey = {"x", new int[]{1, 2}};
        System.out.println(Arrays.toString(arrey));  // вывод [x, [I@...]
        System.out.println(Arrays.deepToString(arrey)); // вывод [x, [1, 2]]

        Object[] arr2 = new String[2];   // компилируется
        System.out.println("arr2: " + Arrays.toString(arr2));
       // arr2[0] = 42;                    // 💥 ArrayStoreException в рантайме
        arr2[0] = "42";
        System.out.println("arr2 после добавления элемента: " + Arrays.toString(arr2));


        int[] a = {1, 2}, b = {1, 2};
        System.out.println(a);          // [I@1b6d3586 — не содержимое!
        System.out.println(a.equals(b));                    // false — сравниваются ссылки
        System.out.println(a == b);                         // false — сравниваются ссылки
        System.out.println(Arrays.equals(a, b));            // true
        System.out.println(Arrays.toString(a));
    }
}
