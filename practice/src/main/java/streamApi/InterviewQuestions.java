package streamApi;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class InterviewQuestions {

    public static void main(String args[]) {

        List<String> names = Arrays.asList("Banana", "Guava", "Apple", "Goat");
        // output => A-> 1, B->1, G-> 2, nr of words starting with letter

        Map<Character, Long> resNames = names.stream()
                .map(a -> (char) a.charAt(0))
                .collect(Collectors.groupingBy(b -> b,
                        Collectors.counting()));

        System.out.println(resNames);

        List<String> grid = Arrays.asList("Sudhanshu", "Rohit", "Grid Dynamics");
        // wors with max nr of vowels

        List<String> dridAns = grid.stream()
                .collect(Collectors.groupingBy(
                        a -> countVowels(a),
                        Collectors.toList()
                ))
                .entrySet()
                .stream()
                .sorted((a, b) -> (int) b.getKey() - a.getKey())
                .limit(1)
                .flatMap(a -> a.getValue().stream()).toList();

        System.out.println("String with Max nr of Vowels : "+dridAns);
    }

    public static int countVowels(String s) {

        s = s.toLowerCase();
        int n = s.length(), res = 0;
        for (char c : s.toCharArray()) {

            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u')
                res++;
        }
        return res;
    }
}
