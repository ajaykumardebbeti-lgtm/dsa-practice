package java8.src;

import java.util.Arrays;
import java.util.Locale;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class AnagramsString {
    public static void main(String[] args) {
        String s1 = "RaceCar";
        String s2 = "CarRace";

     s1 = Stream.of(s1.split("")).map(String::toUpperCase).sorted().
             collect(Collectors.joining());
      s2 = Stream.of(s2.split("")).map(String::toUpperCase).sorted().
                collect(Collectors.joining());

        if (s1.equals(s2))
        {
            System.out.println("Two strings are anagrams");
        }
        else
        {
            System.out.println("Two strings are not anagrams");
        }


        //System.out.println(isAnagram(s1, s2) ? "Two strings are anagrams" : "Two strings are not anagrams");
    }
    public static Boolean isAnagram(String s1, String s2) {
        char first[] =s1.toUpperCase().toCharArray();
        char second[] =s2.toUpperCase().toCharArray();
        Arrays.sort(first);
        Arrays.sort(second);
        return Arrays.equals(first,second);
    }
    
    public static Boolean isAnagram1(String s1, String s2) {
        char[] firstArray = s1.toUpperCase().toCharArray();
        char[] secondArray = s2.toUpperCase().toCharArray();
        Arrays.sort(firstArray);
        Arrays.sort(secondArray);
        return Arrays.equals(firstArray,secondArray);
    }





}
