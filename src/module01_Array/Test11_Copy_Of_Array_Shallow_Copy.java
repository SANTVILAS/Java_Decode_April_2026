package module01_Array;

public class Test11_Copy_Of_Array_Shallow_Copy {

    public static void main(String[] args) {

        int arr[] = {90,100,40,5,30,20,50};

        for(int elem:arr){
            System.out.print(elem+" ");
        }

        int brr[] =arr;
        arr[0] = 1000;

        System.out.println();
        for(int elem:arr) {
            System.out.print(elem + " ");
        }

        System.out.println(arr[0]);// yahan original array ka 0th index change ho gaya hai
        //isse thik se copy nhi hona bolte hai shallow copy
        System.out.println(brr[0]);// yahan bhi change ho gaya hai kyuki brr me arr ka reference store hua hai
    }
}

