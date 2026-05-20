package module10_Streams.section02_mislenous_question;


import java.util.stream.Stream;

class Test06{
    public static void main(String[] args) {

        Stream<Object> emptyObject =Stream.empty();
        emptyObject.forEach(e->{
            System.out.println(e);
        });
    }
   }

