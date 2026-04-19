package module02_String;

public class Test19_Reverse_String_Without_String_Builder {

    public static void reverse(StringBuilder sb,int i,int j){

        //this is need to be add in notes

        // i mistaken to take in j-1 in reverse string
        while(i<j){
            char ch = sb.charAt(i);
            sb.setCharAt(i, sb.charAt(j));
            sb.setCharAt(j, ch);
            i++;
            j--;
        }
    }

    public static void main(String[] args) {

        String str ="I am santvilas keshari";

        // pahle iterarte krte hai
        int i=0;
        int j=0;
        int n= str.length();

        StringBuilder sb = new StringBuilder(str);
        while(j<n){

            if(str.charAt(j)!=' '){

                j++;
            }else{
                //reverse krte hai
                reverse(sb,i,j-1);
                i=j+1;
                j=i;
            }



        }
        reverse(sb,i,j-1);
        System.out.println(sb);
    }
}
