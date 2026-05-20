package module10_Streams.section01_Top50_Questions;

import java.util.HashMap;
import java.util.Map;

public class Test05_Count_Number_Of_Words {

    static void main() {
        String str="this is is done by saket saket";

        String[] splitedWords=str.split(" ");

        Map<String,Integer> map = new HashMap<>();

        for(String elem:splitedWords){

            if(!map.containsKey(elem)){
                map.put(elem,1);
            }else{
                map.put(elem,map.get(elem)+1);
            }

        }

       for(Map.Entry<String,Integer> entry: map.entrySet()){
           System.out.println(entry);
       }
    }
}
