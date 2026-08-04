package java8.src;

import java.util.Arrays;

public class FibonacciSeries {
    public static void main(String[] args) {
        int first = 0;
        int second = 1;
        for(int i=0; i<20; i++) {
            System.out.print(" "+first);
            int next = first+second;
            first = second;
            second = next;
        }
    }
}
