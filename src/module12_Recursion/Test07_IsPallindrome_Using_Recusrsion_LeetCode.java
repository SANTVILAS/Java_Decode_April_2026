package module12_Recursion;

public class Test07_IsPallindrome_Using_Recusrsion_LeetCode {

    public static boolean checkpallindrome(String str, int left, int right) {



        if (right > left) {
            return true;
        }

        if (str.charAt(left) != str.charAt(right)) {
            return false;
        }

        return checkpallindrome(str, left + 1, right - 1);

    }

    public static boolean isPalindrome(int n) {

        //Convert interger into String then only we can deal with charAt() method
        Math.abs(n);
        String str = String.valueOf(n);
        return checkpallindrome(str, 0, str.length() - 1);
    }

    public static void main(String[] args) {
        int n = 13331;

        boolean ans = isPalindrome(n);
        System.out.println(ans);

    }
}
