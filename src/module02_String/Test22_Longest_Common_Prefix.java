package module02_String;

import java.util.Arrays;

public class Test22_Longest_Common_Prefix {

    public static String longestCommonPrefix(String[] arr) {

        if (arr == null || arr.length == 0) {
            return "";
        }

        Arrays.sort(arr); // Sort the array to bring similar prefixes together

        //I have taken first and last string after sorting because they will have the least common prefix among all the strings in the array

        // Convert the first and last strings to character arrays for comparison



        char[] first = arr[0].toCharArray();
        char[] last = arr[arr.length - 1].toCharArray();

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < first.length && i < last.length; i++) {

            if (first[i] != last[i]) {
                break;
            }

            sb.append(first[i]);
        }

        return sb.toString();
    }

    public static void main(String[] args) {

        String[] arr = {"flower","flow","flight"};

        String ans = longestCommonPrefix(arr);

        System.out.println(ans);
    }
}