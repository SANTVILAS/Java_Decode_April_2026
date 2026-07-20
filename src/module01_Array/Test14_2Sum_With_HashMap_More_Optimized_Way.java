package module01_Array;

public class Test14_2Sum_With_HashMap_More_Optimized_Way {

    static void main() {

        int[] nums = {15, 12, 4, 16, 9, 8, 24, 0};
        int sum = 24;

        java.util.Map<Integer, Integer> map = new java.util.HashMap<>();


        for(Integer num:nums){

            int compliment = sum - num;

            if(map.containsKey(compliment)){
                System.out.println(compliment+" "+num);
            }
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
    }
}
