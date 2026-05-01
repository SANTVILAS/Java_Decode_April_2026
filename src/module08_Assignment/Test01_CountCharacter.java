package module08_Assignment;

import java.util.HashMap;
import java.util.Map;

public class Test01_CountCharacter {

    static void main() {

        String str = "aaaccadddeef";
        char[] arr=str.toCharArray();

        Map<Character,Integer> map = new HashMap<>();

       /* for(int i=0;i<arr.length;i++){

            if(!map.containsKey(arr[i])){
                map.put(arr[i],1);
            }else{
                map.put(arr[i],map.get(arr[i])+1);
            }
        }*/

        for(Character c:arr){
            if(map.get(c)==null){
                map.put(c,1);
            }else{
                map.put(c,map.get(c)+1);
            }
        }

        System.out.println(map);
    }
}
