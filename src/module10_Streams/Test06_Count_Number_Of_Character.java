package module10_Streams;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Test06_Count_Number_Of_Character {

    public static Map<Character,Integer> countNumberOfCharacter(String str){
        char[] ch =str.toCharArray();


        Map<Character,Integer> map = new HashMap<>();
        for(Character c:ch){
            if(!map.containsKey(c)){
                map.put(c,1);
            }
            else{
                map.put(c,map.get(c)+1);
            }
        }
        return map;
    }

    static void main() {

//java 7
        String str = "aaaccadddeef";;
        Map<Character, Integer> map1=countNumberOfCharacter(str);
        for(Map.Entry<Character,Integer> entry: map1.entrySet()){
            System.out.println(entry);
        }

        //using java 8

        java.util.Map<Character,Long> map =str.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));


        System.out.println("Using java 8");
        for(Map.Entry<Character,Long> entry: map.entrySet()){
            System.out.println(entry);
        }

    }
}
