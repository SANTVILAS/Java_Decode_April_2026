package module03_Conditional_Statement;

public class Test09_Check_Upper_And_Lower_Case {

    public static void main(String[] args) {

        char ch = 'A';

        if(ch>='A' && ch<='Z'){
            System.out.println(ch+" is an Upper Case");
        }else if(ch>='a' && ch<='z'){
            System.out.println(ch+" is a Lower Case");
        }else{
            System.out.println(ch+" is not an Alphabet");
        }

    }
}
