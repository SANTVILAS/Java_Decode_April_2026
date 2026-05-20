package module11_java8.section03_Predicate;

import java.util.function.Predicate;

public class Test02 {
    static void main() {

        String[] str = {"Santvilas","Hansvilas","Prem","Monu","Premvilas"};

        Predicate<String> P2 = s->s.length()>5;

        for(String s:str){
         if(P2.test(s)){
             System.out.println(s+" ");
         }
        }
    }
}
