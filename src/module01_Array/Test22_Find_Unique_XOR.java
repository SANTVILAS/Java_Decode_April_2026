package module01_Array;

public class Test22_Find_Unique_XOR {

 /*   a ^ a = 0 (any number XORed with itself = 0)
    a ^ 0 = a (any number XORed with 0 = itself)
    a ^ b = b ^ a (XOR is commutative)*/

    public static int findUnique_XOR(int arr[]){

        int uniqueElement=0;

        for(int elem:arr){
            uniqueElement=uniqueElement^elem;
        }
        return uniqueElement;
    }

    public static void main(String[] args) {

        int arr[] = {2,3,4,2,3,4,5};
        int uniqueElement=findUnique_XOR(arr);
        System.out.println(uniqueElement);
    }
}
