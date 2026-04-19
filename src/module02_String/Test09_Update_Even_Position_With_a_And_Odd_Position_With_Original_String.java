package module02_String;

public class Test09_Update_Even_Position_With_a_And_Odd_Position_With_Original_String {

    public static void main(String[] args) {
        String str = "Santvilaskeshari";
        String ans  = "";

        for(int i=0;i<str.length();i++){

            if(i%2 == 0){
                ans =ans + 'a';
            }else {
                ans = ans + str.charAt(i);
            }
        }
        System.out.println(ans);
    }
}
