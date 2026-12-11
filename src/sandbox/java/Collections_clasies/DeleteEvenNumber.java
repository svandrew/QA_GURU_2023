package Collections_clasies;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.TreeSet;

public class DeleteEvenNumber {


    public static void main(String[] args) {

        List<Integer> listOfNums = new LinkedList<>();
//        for (int i = 0; i < 99; i++) {
//            listOfNums.add((int) (Math.random() * 21));
//        }

        Random random = new Random();
        for (int i = 0; i < 100; i++) {
            listOfNums.add((int) (random.nextInt(20)));
        }
        System.out.println(listOfNums);

        Iterator<Integer> iterator = listOfNums.iterator();

        while (iterator.hasNext()) {
            if (iterator.next() % 2 == 0) {
                iterator.remove();
            }
        }
        System.out.println(listOfNums);

        Set<Integer> treeSet = new TreeSet<>(listOfNums);
        System.out.println(treeSet);
    }
}
