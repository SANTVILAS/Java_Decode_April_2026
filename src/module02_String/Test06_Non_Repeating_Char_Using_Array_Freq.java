package module02_String;
//done
public class Test06_Non_Repeating_Char_Using_Array_Freq {

    public static void main(String[] args) {

        String str ="leetcode";

        int freq[] = new int[256];
         char[] ch = str.toCharArray();
            for(char c:ch){
                freq[c]++;
            }

         for(char c:ch){
             if(freq[c]==1){
                 System.out.println("First non repeating character is "+c);
                 return;
             }

         }
         System.out.println("No non-repeating character found");
    }


    }

