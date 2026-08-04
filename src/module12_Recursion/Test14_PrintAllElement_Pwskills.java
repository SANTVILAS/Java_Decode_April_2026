package module12_Recursion;

public class Test14_PrintAllElement_Pwskills {


    public static void printNum(int i, int n){

        if(i>=n){
            return;
        }

        System.out.println(i+" ");
        printNum(i+1,n);
    }



    public static void printArray(int i,int arr[]){

        if(i>=arr.length){
            return;
        }

        System.out.println(arr[i]+" ");
        printArray(i+1, arr);
    }

    static void main() {

        int arr[] = {1,2,3,4,5,6,7,8,9,10};
        printNum(1,10);
        System.out.println("================================================");
        printArray(0, arr);//0 isliye kyu ki 0th index se printting krna hai
    }
}
