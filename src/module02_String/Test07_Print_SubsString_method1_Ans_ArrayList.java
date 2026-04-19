package module02_String;

import java.util.ArrayList;
import java.util.List;

public class Test07_Print_SubsString_method1_Ans_ArrayList {


  public static List<String> getAllSubString(String str){
      List<String> result = new ArrayList<>();

      for(int i=0;i<str.length();i++){
          for(int j=i+1;j<=str.length();j++){
              result.add(str.substring(i,j));
          }

      }
      return result;
  }


    public static void main(String[] args) {
      String str ="abcd";

      for(int i =0;i<str.length();i++){
          for(int j=i+1;j<=str.length();j++){
                System.out.println(str.substring(i,j));
          }
      }


        System.out.println("Using method");

      String str1 ="santvilas";


      List<String> result =getAllSubString(str1);

      for(String sub:result){
          System.out.println(sub);

      }

    }
}
