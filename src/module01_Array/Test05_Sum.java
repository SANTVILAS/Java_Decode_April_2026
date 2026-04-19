package module01_Array;

public class Test05_Sum {

    public static void main(String[] args) {
        int arr[] = {10,20,30,40,50};
        int n= arr.length;
        int sum =0;

        for(int i=0;i<n;i++){
            sum = sum + arr[i];
        }
        System.out.println("Sum of all element in array is : "+sum);
    }

}
