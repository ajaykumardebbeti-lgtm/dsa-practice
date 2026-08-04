package java8.src;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class LambdaEx1 {
    public static void main(String[] args) {
        List<Emploeyee> emploeyeeList = new ArrayList<>();
        emploeyeeList.add(new Emploeyee(1, "ajay", 10000));
        emploeyeeList.add(new Emploeyee(2, "kumar", 15000));
        emploeyeeList.add(new Emploeyee(3, "swathi", 100000));
        emploeyeeList.add(new Emploeyee(4, "Ashwika", 140000));
        emploeyeeList.add(new Emploeyee(4, "Srihitha", 150000));
        //emploeyeeList.forEach(e1-> System.out.println(e1.name));
        //emploeyeeList.forEach(e1-> Collectors.toCollection(e1.sal));
        // Compute sum of salaries of employee
        emploeyeeList.stream().forEach(e1-> System.out.println("EMPLOYEE NAME "+e1.name+" Salary "+e1.sal));


    }
}
