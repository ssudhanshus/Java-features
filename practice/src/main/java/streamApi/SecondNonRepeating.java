package streamApi;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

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

        // indexes with vowel characters
        String str1 = str.toLowerCase();

        List<Integer> vowelIndex = IntStream.range(0, str.length())
                .filter(b-> {
                    char a = str1.charAt(b);
                    return (a == 'a' || a == 'e' || a == 'i' || a == 'o' || a == 'u');
                })
                .boxed().toList();

        System.out.println(vowelIndex);
    }
}
