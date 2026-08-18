package module14_Binary_Search;

import javax.swing.text.FlowView;

public class Test03_Lower_Bound_Pwskills {





    static void main() {


        int arr[] = {10,20,30,46,46,40,50,60,65,70,80};
        int target = 40;

        int n = arr.length;

        int lb = n;

        int low = 0;
        int high = arr.length-1;

        while(low <= high){

            int mid = low + (high - low) / 2;

            if(arr[mid]>=target){

                lb = Math.min(lb,mid);
                high = mid - 1;
            } else {
                low = mid + 1;
            }

        }
        System.out.println(lb);
    }

}
