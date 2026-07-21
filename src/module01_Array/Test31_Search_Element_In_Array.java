package module01_Array;

public class Test31_Search_Element_In_Array {

    public static void main(String[] args) {

        int[] arr = {5, 8, 2, 9};
        int key = 2;

        boolean isFound = false;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == key) {
                isFound = true;
                System.out.println("Element found at index: " + i);
                break;
            }
        }

        if (!isFound) {
            System.out.println("Element not found");
        }
    }
}