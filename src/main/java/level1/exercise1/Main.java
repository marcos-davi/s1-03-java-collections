package level1.exercise1;


import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        List<Month> months = new ArrayList<>();
        months.add(new Month("January"));
        months.add(new Month("February"));
        months.add(new Month("March"));
        months.add(new Month("April"));
        months.add(new Month("May"));
        months.add(new Month("June"));
        months.add(new Month("July"));
        months.add(new Month("September"));
        months.add(new Month("October"));
        months.add(new Month("November"));
        months.add(new Month("December"));


        System.out.println("--- ArrayList without August (" + months.size() + " elements) ---");
        System.out.println(months);

        months.add(7, new Month("August"));

        System.out.println("\n--- ArrayList after inserting August at index 7 (" + months.size() + " elements) ---");
        System.out.println(months);

        Set<Month> monthSet = new HashSet<>(months);
        boolean addedDuplicate = monthSet.add(new Month("August"));
        boolean addedDuplicateIgnoreCase = monthSet.add(new Month("january"));

        System.out.println("\n--- HashSet duplicate check ---");
        System.out.println("Added duplicate 'August'? " + addedDuplicate);
        System.out.println("Added duplicate 'january'? " + addedDuplicateIgnoreCase);
        System.out.println("HashSet size: " + monthSet.size());

        System.out.println("\n--- Iterating HashSet with for-each loop ---");
        for (Month month : monthSet) {
            System.out.println(month);
        }

        System.out.println("\n--- Iterating HashSet with Iterator ---");
        Iterator<Month> iterator = monthSet.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}
