package module10_Streams.section05_Filter;

import java.util.ArrayList;

public class Test01_Without_Filter {

    static void main() {

        ArrayList<Integer> list = new ArrayList();

        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        list.add(7);
        list.add(8);
        list.add(9);
        list.add(10);
       // System.out.println(list);

        ArrayList<Integer> newList = new ArrayList();

        for (Integer x : list) {
            if (x % 2 == 0) {
                newList.add(x);
            }

        }

        newList.forEach(x-> System.out.println(x));
    }

}
