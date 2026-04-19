//package module01_Array;
//
//public class Test08_Second_Highest_Element {
//
//    public static void main(String[] args) {
//
//        int arr[]= {10,50,30,40,20,90};
//
//        int highest = Integer.MIN_VALUE;
//        int secondHighest = Integer.MIN_VALUE;
//
//        for(int i=0;i<arr.length;i++){
//            if(arr[i]>highest){
//                secondHighest = highest;
//                highest = arr[i];
//            }
//            if(arr[i]<highest  && arr[i]>secondHighest){
//                secondHighest = arr[i];
//            }
//        }
//        System.out.println("secondHighest = " + secondHighest);
//
//    }
//}

package module01_Array;

public class Test08_Second_Highest_Element {

    // Separate method for finding second highest
    public static int findSecondHighest(int[] arr) {
        if (arr == null || arr.length < 2) {
            throw new IllegalArgumentException("Array must have at least 2 elements");
        }

        int highest = Integer.MIN_VALUE;
        int secondHighest = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > highest) {
                secondHighest = highest;
                highest = num;
            } else if (num < highest && num > secondHighest) {
                secondHighest = num;
            }
        }

        if (secondHighest == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Array must have at least 2 distinct elements");
        }

        return secondHighest;
    }

    public static void main(String[] args) {
        int arr[] = {10, 50, 30, 40, 20, 90};

        try {
            int secondHighest = findSecondHighest(arr);
            System.out.println("Second Highest = " + secondHighest);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

