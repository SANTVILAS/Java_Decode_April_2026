package module02_String;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class Test06_Non_Repeating_Character_HashMap_LinkedHashMap {

    public static void main(String[] args) {

        String str = "geekorgeeks";
        char[] ch=str.toCharArray();

        Map<Character,Integer> map = new LinkedHashMap<>();

        for(char elem:ch){
            if(map.containsKey(elem)){
                map.put(elem,map.get(elem)+1);
            }else{
                map.put(elem,1);
            }

        }

   /*     Map<Character,Integer> map = new LinkedHashMap<>();

        for(int i = 0; i < str.length(); i++){
            char c = str.charAt(i);
            map.put(c, map.getOrDefault(c, 0) + 1);
        }*/

        for(Map.Entry<Character,Integer> entry:map.entrySet()){

            if(entry.getValue()==1){
                System.out.println(entry.getKey());
                break;
            }
        }
    }
}
