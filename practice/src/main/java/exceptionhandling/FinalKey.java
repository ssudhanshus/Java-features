package exceptionhandling;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class FinalKey {

    public static void main(String args[]){

        final int ab = 1;
        // compilation error ab = 2;
        // cannot assign a value to final variable

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4);

        Integer sum1 = numbers.stream()
                .reduce(1, (a, b) -> a * b);
        System.out.println("Sum (reduce): " + sum1);

        System.out.println(ab);

    }
}
