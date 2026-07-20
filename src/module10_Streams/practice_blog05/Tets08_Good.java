package module10_Streams.practice_blog05;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


/*1 → seen={1}

        2 → seen={1,2}

        3 → seen={1,2,3}

        4 → complement=3 found
Output [3,4]

        5 → complement=2 found
Output [2,5]

        6 → complement=1 found
Output [1,6]*/

public class Tets08_Good {

    static void main() {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);
        int target = 7;
        Set<Integer> seen = new HashSet<>();

        for(Integer num : numbers){

            int complement = target - num;

            if(seen.contains(complement)){
                System.out.println(
                        Arrays.asList(complement, num)
                );
            }

            seen.add(num);
        }
    }
}
