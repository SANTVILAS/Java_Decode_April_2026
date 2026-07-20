package module10_Streams.section00_Basics_Conceptual_medium01;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Test12_GroupingBy_First_letter_Fruits {


    static Map<Character, List<String>> groupByFirstLetter(List<String> fruits) {
       Map<Character,List<String>> map = new HashMap<>();

       for(String fruit:fruits){
          Character key=fruit.charAt(0);
          if(!map.containsKey(key)){
              map.put(key,new ArrayList<>());
          }else{
              map.get(key).add(fruit);
          }
       }
       return map;
    }




    static void main() {

     /*   Memory Trick

        Whenever you see:

        groupingBy(x -> something)

        think:

        Take one element
        ↓
        Find its group (key)
        ↓
        If group exists → Add to it
        ↓
        Else → Create new group*/

        List<String> fruits = List.of(
                "Apple",
                "Banana",
                "Avocado",
                "Orange",
                "Blueberry",
                "Mango",
                "Apricot"
        );

        Map<Character, List<String>> map=fruits.stream().collect(Collectors.groupingBy(x->x.charAt(0)));

  //it will autmaticlaly created List corresponding to key
        System.out.println(map);

        System.out.println("=======================");

        Map<Character, List<String>> result = groupByFirstLetter(fruits);

        System.out.println(result);


        System.out.println("==============================");

        //nterview Follow-up 3: Convert Fruit Names to Uppercase


        Map<Character, List<String>> ma= fruits.stream().collect(Collectors.groupingBy(s->s.charAt(0),Collectors.mapping(String::toUpperCase,Collectors.toList())));
        System.out.println(ma);
    }

 /*   Whenever you see a groupingBy question, ask yourself:

    Question 1

    What is my key?

    Here

    s -> s.charAt(0)

    Key

            A
    B
            M
    O
    Question 2

    What should I store?

    Original string?

    No.

    Uppercase string.

    String::toUpperCase
    Question 3

    How should I collect them?

    Need a list.

            Collectors.toList()

    Now combine all three.

    groupingBy(
            key,
            mapping(
                    transformation,
            toList()
    )
            )
    General Formula
Collectors.groupingBy(

    classifier,

            Collectors.mapping(

    transformation,

            Collectors.toList()

            )

            )*/
}

/*

Can we store all three in a single String?

Map<Character, String>

No!

Because one key can have multiple values.

        That's why we need:

Map<Character, List<String>>

Meaning:

        'A'  → List of Strings
Visualize It

Initially

        Map

{}

Process Apple

Key = 'A'

Map

A → [Apple]

Process Banana

Key = 'B'

Map

A → [Apple]

B → [Banana]

Process Avocado

Key is again

'A'

Can we overwrite?

A → Avocado

❌ Wrong

We would lose "Apple".

Instead we append it.

A → [Apple, Avocado]

Process Apricot

A → [Apple, Avocado, Apricot]

So every key stores a list.

Think Like School Students

Suppose a teacher groups students by class.

Class A

Rahul
        Aman
Riya

Can the teacher write

A → Rahul

No.

Because there are many students.

        Correct representation

A → [Rahul, Aman, Riya]

Exactly the same happens in groupingBy().*/
