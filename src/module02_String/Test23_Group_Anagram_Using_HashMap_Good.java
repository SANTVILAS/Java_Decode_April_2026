package module02_String;

import java.util.*;

public class Test23_Group_Anagram_Using_HashMap_Good {


    private static ArrayList<ArrayList<String>> groupAnagram(String[] words) {

        //step -1 Create HashMap

        Map<String, ArrayList<String>> map = new HashMap<>();

        //step-2 Iterate over array

        for (String word : words) {

            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            //eat ==aet
            //tea==aet
            //convert char to String
            String key = new String(chars);

         //   map.computeIfAbsent(key, k -> new ArrayList<>()).add(word);

            if (!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
            }

            map.get(key).add("eat");

        }

        return new ArrayList<>(map.values());
    }


    static void main() {

        String[] words = {"eat", "tea", "tan", "ate", "nat", "bat"};
        ArrayList<ArrayList<String>> groups = groupAnagram(words);
        System.out.println(groups);

//String[] words = {"eat", "tea", "tan", "ate", "nat", "bat"};
//[[eat, tea, ate], [tan, nat], [bat]]
    }

}
