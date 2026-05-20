package module10_Streams.section02_conversions;

import java.util.ArrayList;

public class Test02_List_To_Array {

    static void main() {

        ArrayList<Integer> al = new ArrayList<>();
        al.add(10);
        al.add(0);
        al.add(15);
        al.add(5);
        al.add(20);


        java.lang.Integer[] arr = al.stream().toArray(Integer[]::new);

        for(Integer x:arr){
            System.out.println(x+" ");
        }

    }
}
