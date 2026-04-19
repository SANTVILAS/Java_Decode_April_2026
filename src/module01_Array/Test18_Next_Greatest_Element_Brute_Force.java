package module01_Array;

public class Test18_Next_Greatest_Element_Brute_Force {

    public static void main(String[] args) {
        int arr[] ={12,8,41,37,2,49,16,28,21};
        int n = arr.length;
        int ans[] = new int[n];


        //last me -1 aayega kyuki uske baad koi element nahi hai
        ans[n-1]=-1;

        //ab baaki ke elements ke liye next greatest element find karna hai

        for(int i=0;i<arr.length-1;i++){
            int mx = Integer.MIN_VALUE;

            for(int j=i+1;j<arr.length;j++){
                mx= Math.max(mx,arr[j]);
            }
            ans[i] = mx;
        }
        for(int elem:arr){
            System.out.print(elem+" ");
        }

        System.out.println();

        for(int elem:ans){
            System.out.print(elem+" ");
        }
    }
}
