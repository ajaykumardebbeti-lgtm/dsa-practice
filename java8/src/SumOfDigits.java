package java8.src;

import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class SumOfDigits {
    public static void main(String[] args) {
        int i = 56789;
        Integer sum = Stream.of(String.valueOf(i).split("")).
                collect(Collectors.summingInt(Integer::parseInt));
        System.out.println(sum);
    }
}
