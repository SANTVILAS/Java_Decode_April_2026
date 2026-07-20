package module01_Array;

import org.w3c.dom.ls.LSOutput;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;


// Do it by heap as well









/*
After boxed()

Now groupingBy can work.

Stream<Integer>
*/

//Arrays.stream(arr) below

/*It expects

Stream<Integer>

        NOT

IntStream*/



public class Test25_Top3_Frequent_Element_Good {

    public static int[] top3Frequent(int arr[]){

      //calculate frequency , sort it then use limit to 3

        Map<Integer, Long> frequencyMap = Arrays.stream(arr)
                .boxed()//Arrays.stream(arr) ==> this will give is Instream and we expect Stream<Integet>
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()));

        return frequencyMap.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .limit(3)
                .mapToInt(Map.Entry::getKey)
                .toArray();





    }

    static void main() {

        int[] nums = {1,1,1,2,2,3,3,3,3,4,5,5};
        int[] ans=top3Frequent(nums);

        System.out.println(Arrays.toString(ans));
    }


}
