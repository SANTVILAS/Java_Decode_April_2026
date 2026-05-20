package module11_java8.section04_Interview_Questions.Test02_Bank_Of_America;


import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;

////To get the non-duplicate user names in uppercase whose age is greater than 30,

class User {
    private String name;
    private int age;

    public User(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}


public class Test01 {

    static void main() {

        List<User> list = new ArrayList<>();
        list.add(new User("John", 25));
        list.add(new User("Alice", 35));
        list.add(new User("Bob", 40));
        list.add(new User("Alice", 35)); // Duplicate entry

        java.util.Set<String> set =list.stream().filter(user->user.getAge()>30).map(User::getName).collect(Collectors.toSet());

        System.out.println(set);

        System.out.println("=====================================================");

        java.util.List<String> newList =list.stream().filter(user->user.getAge()<30).map(user->user.getName().toUpperCase()).distinct().collect(Collectors.toList());
        System.out.println(newList);


    }
}
