package module11_java8.secion02_Collection_in_java8;

import java.util.TreeSet;

public class Test03_CustomizedSorting_In_TreeMap_With_Lambda_Expression {


    // yahan Colelctions.sort nhi use krenege kyu ki wo list l liye kaam krta hai
    public static void main() {

        TreeSet<Integer> t = new TreeSet<>((I1,I2)->(I1>I2)?-1:(I1<I2)?1:0);
        t.add(10);
        t.add(5);
        t.add(25);
        t.add(15);
        t.add(50);

        System.out.println("Here we have done customized sorting in TreeSet");
        System.out.println(t);




    }
}
