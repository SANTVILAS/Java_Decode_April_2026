package module01_Array;

public class Test17_Sort_0_1_2 {

   public static void    sort_0_1_2_method1(int arr[]){


       int noOfZeros=0;
       int noOfOnes=0;
       int noOfTwos=0;
       // Need to count the number of 0s, 1s and 2s in the array



       for(int i=0;i<arr.length;i++){
           if(arr[i]==0){
               noOfZeros++;
           }else if(arr[i]==1){
               noOfOnes++;
           }else{
               noOfTwos++;
           }
       }

       //Now need to fit the 0s, 1s and 2s in the array

       for(int i=0;i<arr.length;i++){
              if(i<noOfZeros){
                arr[i]=0;
              }else if(i<noOfZeros+noOfOnes){
                arr[i]=1;
              }else{
                arr[i]=2;
              }
       }
    }

    public static void main(String[] args) {


        int arr[] ={0,1,2,0,1,2};
        sort_0_1_2_method1(arr);

        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");

        }

    }
}
