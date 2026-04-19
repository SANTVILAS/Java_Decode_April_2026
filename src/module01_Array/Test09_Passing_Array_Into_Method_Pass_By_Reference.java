package module01_Array;

public class Test09_Passing_Array_Into_Method_Pass_By_Reference {


    //array ko funbction me bhejo toh pass by reference hota hai, pass by value nahi hota hai, pass by reference me array ke address ko pass kiya jata hai, pass by value me array ke value ko pass kiya jata hai, pass by reference me array ke address ko pass kiya jata hai, pass by value me array ke value ko pass kiya jata hai, pass by reference me array ke address ko pass kiya jata hai, pass by value me array ke value ko pass kiya jata hai, pass by reference me array ke address ko pass kiya jata hai, pass by value me array ke value ko pass kiya jata hai, pass by reference me array ke address ko pass kiya jata hai, pass by value me array ke value ko pass kiya jata hai, pass by reference me array ke address ko pass kiya jata hai, pass by value me array ke value ko pass kiya jata hai, pass by reference me array ke address ko pass kiya jata hai, pass by value me array ke value ko pass kiya jata hai, pass by reference me array ke address ko pass kiya jata hai, pass by value me array ke value ko pass kiya jata hai, pass by reference me array ke address ko pass kiya jata hai, pass by value me array ke value ko pass kiya jata hai, pass by reference me array ke address ko pass kiya jata hai, pass by value me array ke value ko pass kiya jata hai, pass by reference me array ke address ko pass kiya jata hai, pass by value me array ke value ko pass kiya jata hai, pass by reference me array ke address ko pass kiya jata hai, pass by value me array ke value ko pas

    //int ko bhejte ho toh pass by value hota hai

    private static void change(int[] arr) {
        arr[0]=100;
    }


    public static void main(String[] args) {
    int arr[] = {10,20,30,40,50};
        System.out.println(arr[0]);
        change(arr);
        System.out.println(arr[0]);
    }


}
