package java8.src;

import java.util.Arrays;
import java.util.List;

public class LastElement {
    public static void main(String[] args) {

        List<String> listOfStrings = Arrays.asList("One", "Two", "Three", "Four", "Five", "Six");

        if (listOfStrings.isEmpty()) {
            System.out.println("The list is empty.");
            return;
        }

        String lastElement = listOfStrings.get(listOfStrings.size() - 1);
        System.out.println(lastElement);

    }
}
