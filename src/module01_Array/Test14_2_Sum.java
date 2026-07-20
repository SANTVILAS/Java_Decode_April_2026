package module01_Array;

public class Test14_2_Sum {

    public static int[] twoSum(int[] arr,int x){

        if(arr==null || arr.length<2){
            return new int[0];
        }


        // 1. Brute Force Approach
        //pahle 2 empty array banayenge jisme hum answer store karenge
        int ans[] = new int[2];


        // ab hum 2 loop chalayenge jisme pahle loop se ek element uthayenge aur dusre loop se uske baad ke elements ko uthayenge
        for(int i=0;i<arr.length;i++){

            boolean flag= false;
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]+arr[j] == x){
                    ans[0]=i;
                    ans[1]=j;
                    flag = true;
                    break;

                }

            }
            if(flag==true){
                break;
            }
        }
  return ans;
    }



    public static void main(String[] args) {

        int arr[] ={2,15,11,7};
        int target = 9;
        int ans[]=twoSum(arr,9);
        for(int x:ans) {
            System.out.print(x+" ");
        }
    }
}
