package module01_Array;
//here arrays are unsorted and we want non dulicates intersection


import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Test29_Intersection_Two_Array_Better_Using_HashSet {


    //
    public static List<Integer> intersection(int[] arr1, int[] arr2) {

        // non sorted array me hai toh

        // set and list ki ka soacho

        // 2 iteration lagege, pahle wle me element ko set me add kro, dusre iteration me

        // list me add karo element as ans aur parallely element ko remove karo, tabhi duplicats hatenge

        Set<Integer> set = new HashSet<>();
        List<Integer> list = new ArrayList<>();


        for(Integer elem:arr1){
            set.add(elem);
        }

        for(Integer elem:arr2){
            if(set.contains(elem)){
             list.add(elem);
             set.remove(elem);
            }

        }

return list;
    }


    static void main() {
        int[] arr1 = {4,9,5,5};
        int[] arr2 = {9,4,9,8,4,5,5};

        System.out.println(intersection(arr1, arr2));

    }

}
