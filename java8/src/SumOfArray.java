package java8.src;

import java.lang.reflect.Array;
import java.util.Arrays;

public class SumOfArray {
    public static void main(String[] args) {
        int[] a = new int[] {45, 12, 56, 15, 24, 75, 31, 89};
        Integer sum = Arrays.stream(a).sum();
        System.out.println("Sum of Array is "+sum);

        double avg = Arrays.stream(a).average().getAsDouble();
        System.out.println("Average of Array "+avg);
    }
}
