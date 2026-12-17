package level1.exercise2;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class Main {
    public static void main(String[] args) {
        List<Integer> original = new ArrayList<>();
        List<Integer> inverse = new ArrayList<>();
        original.add(0);
        original.add(1);
        original.add(2);
        original.add(3);
        original.add(4);

        System.out.println("----------Original List-------------");
        for (Integer i : original) {
            System.out.println(i);
        }

        ListIterator<Integer> it = original.listIterator(original.size());

        System.out.println("----------Inverse List-------------");
        while (it.hasPrevious()) {
            inverse.add(it.previous());
        }
        for (Integer i : inverse) {
            System.out.println(i);
        }


    }
}
