package module01_Array;

public class Test01_Basics_Syntax {

    public static void main(String[] args) {

        int[] arr = new int[5];


        arr[0]=10;
        arr[1]=20;
        arr[2]=30;
        arr[3]=40;
        arr[4]=50;

        System.out.println(arr);

        System.out.println();
        System.out.println(arr[0]);
        System.out.println(arr[1]);
        System.out.println(arr[2]);


        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);

        }

        arr[0]=100;

        System.out.println("after update");
        for(int x:arr){
            System.out.print(x+" ");
        }



    }


}
