package module10_Streams.section01_Top50_Questions;

import java.util.List;
import java.util.stream.Collectors;

public class Test15 {
    public static void main(String[] args) {
        List<String> data = List.of("1", "2", "a", "4");


        List<Integer> result=data.stream()
                .map(item->{
                    try {
                        return Integer.parseInt(item);
                    } catch (NumberFormatException e) {
                        throw new RuntimeException("Error parsing "+item,e);
                    }
                })
                .collect(Collectors.toList());
    }

}
