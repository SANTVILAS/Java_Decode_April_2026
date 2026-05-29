package module10_Streams.section10_medium_blog_Practice;

import java.util.Arrays;
import java.util.List;
import java.util.OptionalDouble;

//Calculate the average age of a list of Person objects using Java streams:

//sum() max() avg() function we can directly apply for Instream , but if you don't
//with insstream , then you have to map it with maptoInt or mapToDouble like below



//we used maptoInt to convert in the form IntStream so that I can use aggreagre function



/*Person Objects
      ↓
mapToInt()
      ↓
              25 30 35
              ↓
average()
      ↓
              30*/


class Person{

    String name;
    Integer age;
    public Person(String name, Integer age) {
        super();
        this.name = name;
        this.age = age;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public Integer getAge() {
        return age;
    }
    public void setAge(Integer age) {
        this.age = age;
    }



}

//



public class Test02_Avrage_Age_From_Person {

    public static void main(String[] args) {

        List<Person> listPerson=Arrays.asList(new Person("santvilas", 30),
                new Person("vilas", 10),
                new Person("keshari", 15));



        OptionalDouble averageAge =

                listPerson.stream()

                        .mapToInt(
                                emp -> emp.getAge()
                        )

                        .average();

        System.out.println(
                averageAge.orElse(0)
        );


    }

}
