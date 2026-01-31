package app;

import java.util.Arrays;
import java.util.List;

public class Zadanie1 {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(15, 8, 23, 4, 42, 16, 11, 30, 7, 19, 2, 35, 28, 13, 6);

        List<Integer> output = numbers.stream()
                .filter(x -> x % 2 == 0)
                .sorted()
                .toList();

        System.out.println(output);
    }
}
