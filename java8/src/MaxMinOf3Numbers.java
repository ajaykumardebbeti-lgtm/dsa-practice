package java8.src;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class MaxMinOf3Numbers {
    public static void main(String[] args) {
        List<Integer> numebrsList = Arrays.asList(45, 12, 56, 15, 24, 75, 31, 89);
        List<Integer> minList = numebrsList.stream().
                sorted().limit(3).collect(Collectors.toList());

        List<Integer> maxList = numebrsList.stream().sorted(Comparator.reverseOrder()).
                limit(3).collect(Collectors.toList());
        minList.stream().forEach(i->System.out.println(" "+i));
        maxList.stream().forEach(i->System.out.println(" "+i));
    }
}
