package module01_Array;

import java.util.Scanner;

public class Test06_Linear_Search {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array:");
        int n = sc.nextInt();
        System.out.println("Enter the elements of the array:");
        int[] arr = new int[n];



        for(int i=0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }

        //
        System.out.println("Enter the target element to search:");
        int x = sc.nextInt();

        //solution
        boolean flag=false;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==x){
                System.out.println("Element found at index: "+i);
                flag=true;
                break;
            }
        }

        if(flag==true){
            System.out.println("Element found in the array");
        }else{
            System.out.println("Element not found in the array");
        }
    }
}
