package module01_Array;

public class Test19_Intersection_Of_Two_Array_Using_Two_Pointer {

    public static void main(String[] args) {

        int[] arr1 = {1, 2, 4, 5, 6};
        int[] arr2 = {2, 3, 5, 7};

        int i = 0;
        int j = 0;

        while(i<arr1.length && j<arr2.length){

            if(arr1[i] == arr2[j]){
                System.out.println(arr1[i]);
                i++;
                j++;

            } else if (arr1[i]<arr2[j]) {
                i++;
            } else {
                j++;

            }

        }



    }
}
