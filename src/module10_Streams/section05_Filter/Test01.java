package module10_Streams.section05_Filter;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Test01 {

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
        System.out.println(list);

        java.util.List<Integer> list1 =list.stream().filter(x->x%2==0).collect(Collectors.toList());

        list1.forEach(x-> System.out.println(x));

    }
}
