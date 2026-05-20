package module10_Streams.section05_Filter;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Test03_Filter_Map {
    static void main(String[] args) {

        ArrayList<String> al = new ArrayList<>();
        al.add("santvilaskeshari");
        al.add("premvilaskeshari");
        al.add("Hansvilaskeshari");
        al.add("santvila");
        al.add("vilas");
        System.out.println(al);

        java.util.List<String> newList =al.stream().filter(x->x.length()>9).collect(Collectors.toList());
        System.out.println(newList);


        System.out.println();


        java.util.List<String> list2 =al.stream().filter(x->x.length()>9).map(x->x.toLowerCase()).collect(Collectors.toList());
        System.out.println(list2);


        System.out.println();



        long noOfWords =al.stream().filter(x->x.length()>9).count();
        System.out.println(noOfWords);

    }
}
