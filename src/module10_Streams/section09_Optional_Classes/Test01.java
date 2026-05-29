package module10_Streams.section09_Optional_Classes;


import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

class Customer {

    private int id;
    private String name;
    private String email;
    private List<String> phoneNumbers;

    public Customer() {
    }

    public Customer(int id, String name, String email, List<String> phoneNumbers) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phoneNumbers = phoneNumbers;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Optional<String> getEmail() {
        return Optional.ofNullable(email);
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<String> getPhoneNumbers() {
        return phoneNumbers;
    }

    public void setPhoneNumbers(List<String> phoneNumbers) {
        this.phoneNumbers = phoneNumbers;
    }
}


public class Test01 {
    static void main() {

   Customer customer = new Customer(101,"John",null, Arrays.asList("1234","456"));
   //empty
        //of
        //ofNullable

        java.util.Optional<Objects> emptyOptional =Optional.empty();
        System.out.println(emptyOptional);


    }
}
