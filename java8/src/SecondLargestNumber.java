package java8.src;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SecondLargestNumber {

    public static void main(String[] args) {
        List<Integer> listOfIntegers = Arrays.asList(45, 12, 56, 15, 24, 75, 31, 89,131,90);
        Integer n1 = listOfIntegers.stream().
                sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
        System.out.println("Second heighest Number "+n1);


    }
}
