package module12_Recursion;

public class Test09_Array_Sorted_Coding_Ninjas {

    public static boolean checkSorted(int arr[]) {
        //base case

            if (arr.length <= 1) {
                return true;
            }
            int smallInput[] = new int[arr.length - 1];

            // first index ko ignore krna hai, 1 st index se strat karo
            for(int i=1;i<arr.length;i++){
                 smallInput[i-1]=arr[i];
            }
            boolean smallAns=checkSorted(smallInput);

            if(!smallAns){
                return false;
            }
            //yahan se neeche tab ayenge jab (n-1) elements sorted hain

            if(arr[0]<arr[1]){
                return true;
            } else {
                return false;
            }
    }

    public static boolean checkSorted2(int arr[]) {
        //base case

        if (arr.length <= 1) {
            return true;
        }

        if(arr[0]>arr[1]){
            return false;
        }
        int smallInput[] = new int[arr.length - 1];

        // first index ko ignore krna hai, 1 st index se strat karo
        for(int i=1;i<arr.length;i++){
            smallInput[i-1]=arr[i];
        }
        return checkSorted2(smallInput);
    }

//this function will cheeck if array sorted from startIndex to End Index
    private static boolean checkSortedBetter_IntermOf_Space(int input[],int startIndex){

        //base case
        if(startIndex==input.length-1){
            return true;
        }
        if(input[startIndex] > input[startIndex + 1]){
            return false;
        }

        boolean smallAns=  checkSortedBetter_IntermOf_Space(input, startIndex + 1);
        return smallAns;

    }

    public static boolean checkBetter(int input[]){ //helper method

        return checkSortedBetter_IntermOf_Space(input, 0);
    }

    public static void main(String[] args) {

        int arr[] = {1, 3, 5, 10, 8, 9};
        //System.out.println(checkSorted(arr));

     //   System.out.println(checkSorted2(arr));
       // System.out.println(checkSortedBetter_IntermOf_Space(arr, 0));

        System.out.println(checkBetter(arr));

    }
}

//dry run for checkSorted2

/*Visual Dry Run
{1,3,5,10,8,9}
 1<3 ✔
        ↓
        {3,5,10,8,9}
        3<5 ✔
        ↓
        {5,10,8,9}
        5<10 ✔
        ↓
        {10,8,9}
        10>8 ✘

Return false
Intuition

The function checks only the first two elements of the current array.

If they are sorted:

Current array:
        [1,3,5,10,8,9]

Check

1 <= 3 ✔

Then it removes the first element and asks the same question for the remaining array:

        [3,5,10,8,9]

Again

3 <= 5 ✔

Remove first element

[5,10,8,9]

Again

5 <= 10 ✔

Remove first element

[10,8,9]

Now

10 <= 8 ✘

So the array is not sorted.

Recursive Thinking

Every recursive call assumes:

        "I have already verified the first pair. Now let recursion verify the rest of the array."*/

