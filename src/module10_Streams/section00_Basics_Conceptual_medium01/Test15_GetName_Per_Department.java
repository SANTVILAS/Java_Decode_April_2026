package module10_Streams.section00_Basics_Conceptual_medium01;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Test15_GetName_Per_Department {

    static void main() {


        record Emp(String dept, String name) {}
        List<Emp> emps = List.of(new Emp("IT","A"), new Emp("IT","B"), new Emp("HR","C"));

        Map<String, List<String>> empGroupByDartmentForNameCollecting= emps.stream()
                .collect(Collectors.groupingBy(Emp::dept,Collectors.mapping(Emp::name,Collectors.toList())));


        System.out.println(empGroupByDartmentForNameCollecting);


    }
}
