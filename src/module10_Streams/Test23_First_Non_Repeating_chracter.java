package module10_Streams;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class Test23_First_Non_Repeating_chracter {

    static void main() {

        String str="hhello";
        char[] arr=str.toCharArray();

        Map<Character,Integer> map = new LinkedHashMap<>();

        for(Character c:arr){
            if(!map.containsKey(c)){
                map.put(c,1);
            }
            else{
                map.put(c,map.get(c)+1);
            }
        }

        System.out.println(map);

        for(Map.Entry<Character,Integer> entry:map.entrySet()){
            if(entry.getValue()==1){
                System.out.println(entry.getKey());
                break;

            }
        }

    }
}
