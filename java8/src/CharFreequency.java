package java8.src;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CharFreequency {
    public static void main(String[] args) {
        String inputString = "Java Concept Of The Day";
         Map<Character,Long> coutingChars =   inputString.chars().mapToObj(c->(char)c).
                 collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        System.out.println(coutingChars);
    }
}
