package module01_Array;

public class Test18_Next_Greatest_Element_Optimized {

    private static int[] nextGreaterElement(int[] arr) {

        //loop me ulta chalaenge
        //to optim,ize reverse iterate krnma hoga

        int[] ans = new int[arr.length];

        int n= arr.length;
        ans[n-1]=-1;
        int nge =ans[n-1];

        for(int i=n-2;i>=0;i--){
           ans[i]=nge;
           nge = Math.max(nge,arr[i]);
        }

return ans;
    }



    public static void main(String[] args) {

        int arr[] ={12,8,41,37,2,49,16,28,21};
        int[] result = nextGreaterElement(arr);

        for (int i : result) {
            System.out.print(i + " ");
        }
    }


}