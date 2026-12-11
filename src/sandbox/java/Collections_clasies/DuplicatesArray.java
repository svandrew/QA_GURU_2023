package Collections_clasies;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.Scanner;

public class DuplicatesArray {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();

        int[] arr = new int[size];

        Random rnd = new Random();

        for (int i = 0; i < size; i++) {
            arr[i] = rnd.nextInt(20);
        }

        System.out.println(Arrays.toString(arr));
        Map<Integer, Integer> duplocatesMap = new HashMap<>();

        for (int i : arr) {
            if (duplocatesMap.containsKey(i)){
                int duplicateCount = duplocatesMap.get(i);
                duplocatesMap.put(i, ++duplicateCount);
            }
            else {
                duplocatesMap.put(i, 0);}

        }
        System.out.println(duplocatesMap);
        duplocatesMap.forEach((p,t) ->System.out.println(p+" -> " +t));
        duplocatesMap.entrySet().forEach(System.out::println);
    }
}
