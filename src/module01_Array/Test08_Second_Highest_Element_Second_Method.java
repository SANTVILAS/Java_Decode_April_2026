package module01_Array;

public class Test08_Second_Highest_Element_Second_Method {

    public static void main(String[] args) {

        int arr[] = {10, 50, 30, 40, 20, 90};
        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;


        for(int i=0;i<arr.length;i++){
          if(arr[i]>max){
                max=arr[i];
          }
        }

        for(int i=0;i<arr.length;i++){
            if(arr[i]>secondMax && arr[i]<max){
                secondMax=arr[i];
            }
        }

        System.out.println("secondMax = " + secondMax);
        System.out.println("max = " + max);
    }
}
