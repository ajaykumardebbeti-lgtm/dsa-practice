package java8.src;

import java.util.Arrays;
import java.util.stream.IntStream;

public class ArrayMerge {
    public static void main(String[] args) {
        int[] a = new int[] {4, 2, 5, 1};

        int[] b = new int[] {8, 1, 9, 5};

       int[] c = Arrays.stream(IntStream.concat(Arrays.stream(a),Arrays.stream(b)).toArray())
               .distinct().sorted().toArray();
        System.out.println(Arrays.toString(c));

    }
}
