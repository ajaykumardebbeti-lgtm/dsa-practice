package java8.src;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class DuplicateElements {
    public static void main(String[] args) {
        List<String> listOfStrings = Arrays.asList("Java", "Python", "C#", "Java", "Kotlin", "Python");
       List<String> uniqueStringsList = listOfStrings.stream().distinct().collect(Collectors.toList());
        uniqueStringsList.forEach(System.out::println);

    }
}
