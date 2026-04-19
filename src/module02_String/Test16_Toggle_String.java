package module02_String;

public class Test16_Toggle_String {
    public static void main(String[] args) {

        String str = "SanTviLAs";

        StringBuilder sb = new StringBuilder(str);

       /* for(int i=0;i<str.length();i++){
            char ch =(char)str.charAt(i);
            if(ch>='a' && ch<='z'){
                sb.append((char)(ch-32));

            }else if(ch>='A' && ch<='Z'){
                sb.append((char)(ch+32));
            }else{
                System.out.println("Invalid character found: " + ch);
                sb.append(ch); // Append the invalid character as is
            }

        }*/

        for(int i=0;i<str.length();i++){
           char ch=str.charAt(i);
            int assci=(char)ch;
            if(assci>=65 && assci<=90){
                assci =assci+32;
                ch=(char)assci;
                sb.setCharAt(i,ch);
            }else if(assci>=97 && assci<=122){
                assci=assci-32;
                ch=(char)assci;
                sb.setCharAt(i,ch);
            }

        }

        System.out.println(sb.toString());
    }
}
