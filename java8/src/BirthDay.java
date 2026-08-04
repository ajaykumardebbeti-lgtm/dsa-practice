package java8.src;

import java.time.LocalDate;
import java.time.chrono.ChronoLocalDate;

public class BirthDay {
    public static void main(String[] args) {
        LocalDate birthday = LocalDate.of(1984,03,10);
        LocalDate now = LocalDate.now();
        int age = now.getYear() - birthday.getYear();
        System.out.println("Age is: " + age);

    }
}
