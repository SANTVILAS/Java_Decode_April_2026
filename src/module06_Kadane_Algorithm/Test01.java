package module06_Kadane_Algorithm;


//https://www.youtube.com/watch?v=w4W6yya1PIc


/*
        sum += arr[i]
        max = Math.max(max, sum)
        if(sum < 0) sum = 0
*/


import static java.lang.Math.max;

public class Test01 {

    public static int maxSubArray(int[] nums) {

        int curr_Sum = 0;
        int maxi_Sum = nums[0];

        for (int i = 0; i < nums.length; i++) {


            //step-1
            curr_Sum = curr_Sum + nums[i];

            //step-2

            maxi_Sum = max(maxi_Sum, curr_Sum);

            //step-3

            if (curr_Sum < 0) {
                curr_Sum = 0;
            }


        }
        return maxi_Sum;
    }


    static void main() {
        int arr[] = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        int maxSum = maxSubArray(arr);
        System.out.println(maxSum);
    }
}


