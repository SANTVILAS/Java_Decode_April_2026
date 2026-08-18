package module14_Binary_Search;

public class Test02_Square_root_of_Number_xLeetcode_69 {


    //conver int into long to accep in leetcode

    //

    public static int mySqrt(int x) {

        int low = 0;
        int high = x;

        while(low<=high){

            int mid = low + (high - low) / 2;
            if(mid*mid ==x){
                return mid;
            }else if(mid * mid > x){
                high = mid - 1;
            }else{
                low = mid + 1;
            }
        }
        return high;  //imp this line is for when the exact square root is not found, return the largest integer whose square is less than or equal to x

    }

    public static void main(String[] args) {


       int ans= mySqrt(16);
        System.out.println(ans);

    }
}
