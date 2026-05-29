package module10_Streams.section09_Optional_Classes;

import java.util.Optional;

public class Test02_UserDetails {

    public Optional<String> findUserById(int userId) {

        if (userId == 0) {
            return Optional.empty();
        } else {
            return Optional.ofNullable("santvilas");
        }
    }

    public static void main(String[] args) {

        Test02_UserDetails userDetails =
                new Test02_UserDetails();

        Optional<String> userName =
                userDetails.findUserById(123);

        userName.ifPresentOrElse(

                uname -> System.out.println(uname),

                () -> System.out.println(
                        "Username not found")
        );
    }
}