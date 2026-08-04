package java8.src;

import java.util.Arrays;
import java.util.stream.Collectors;

public class ReverseWords {

    public static void main(String[] args) {
        String str = "How to find only duplicate elements with its count from the String ArrayList in Java8";
        String reversedString = Arrays.stream(str.split(" ")).map(word->new StringBuffer(word).reverse().toString()).
                collect(Collectors.joining(" "));

        System.out.println(reversedString);
    }
}
