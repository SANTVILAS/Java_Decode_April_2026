package module12_Recursion;

public class Test02_Sum {

    //in this method focued on return type
    public static int sum(int n){
        //base case
        if(n==1 || n==0){
            return n;
        }

        return n  + sum(n-1);

    }


    static void main() {
        int n=6;
        int ans=sum(n);

        System.out.println(ans);
    }
}
