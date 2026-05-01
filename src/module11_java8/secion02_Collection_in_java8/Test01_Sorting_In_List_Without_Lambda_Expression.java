package module11_java8.secion02_Collection_in_java8;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Test01_Sorting_In_List_Without_Lambda_Expression {

    // Make it static
    static class MyComparator implements Comparator<Integer> {

        @Override
        public int compare(Integer I1, Integer I2) {
            return (I1 > I2) ? -1 : (I1 < I2) ? 1 : 0; // descending
        }
    }

    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(5);
        list.add(25);
        list.add(15);
        list.add(50);

        System.out.println("Before Sorting (default ascending)");
        Collections.sort(list);
        System.out.println(list);

        System.out.println("After sorting (descending using Comparator)");
        Collections.sort(list, new MyComparator());
        System.out.println(list);
    }
}