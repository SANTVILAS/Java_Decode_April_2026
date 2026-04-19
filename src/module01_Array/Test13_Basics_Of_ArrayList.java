package module01_Array;

import java.util.ArrayList;

public class Test13_Basics_Of_ArrayList {

    public static void main(String[] args) {

        ArrayList<Integer> list= new ArrayList<>();
        System.out.println(list.size());
        list.add(10);
        System.out.println(list.size() );
        list.add(20);
        list.add(30);
        System.out.println(list.size() );
        System.out.println(list);
        list.remove(1);
        System.out.println(list);
    }
}
