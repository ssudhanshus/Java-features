package streamApi;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class SecondNonRepeating {

    public static void main(String args[]){

        String str = "Java";

        Optional<Character> ans = str.chars()
                .mapToObj(a-> (char) a)
                .collect(Collectors.groupingBy(
                        b-> b,
                        LinkedHashMap:: new,
                        Collectors.counting()

                ))
                .entrySet()
                .stream()
                .filter(c-> c.getValue() == 1)
                .map(Map.Entry::getKey)
                .skip(1)
                .findFirst();

        System.out.println(ans);
    }
}
