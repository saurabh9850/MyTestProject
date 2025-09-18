package StreanOnEmplPractice;

import java.util.*;
import java.util.stream.Collectors;

public class DemoForOprOnStream {

    static List<Employee> employees = Arrays.asList(
            new Employee(1, "Abraham", 29, "IT", "Mumbai", 20000, "Male"),
            new Employee(2, "Mary", 27, "Sales", "Chennai", 25000, "Female"),
            new Employee(3, "Joe", 28, "IT", "Chennai", 22000, "Male"),
            new Employee(4, "John", 29, "Sales", "Gurgaon", 29000, "Male"),
            new Employee(5, "Liza", 25, "Sales", "Bangalore", 32000, "Female"),
            new Employee(6, "Peter", 27, "Admin", "Mumbai", 31500, "Male"),
            new Employee(7, "Harry", 30, "Research", "Kochi", 21000, "Male")
    );

    public static void main(String[] args) {


        Map<String,Double> map6=employees.stream().collect(Collectors.toMap(i->i.getName(),i->i.getSalary()));
        System.out.println(map6);
        //Employee with starts alpha "a"
        List<Employee> list = employees.stream().filter(i -> i.getName().startsWith("A")).toList();
        System.out.println(list);

        //Department with name
        Map<String,List<Employee>> list1=employees.stream().collect(Collectors.groupingBy(Employee::getDepartNames));
        System.out.println(list1);

        //Employee count
        long count=employees.stream().count();
        System.out.println(count);

        //Max age of Employee
        int age=employees.stream().mapToInt(Employee::getAge).max().getAsInt();
        System.out.println(age);

        //all department names
        List<String> list3=employees.stream().map(Employee::getDepartNames).distinct().toList();
        System.out.println(list3);
//
        //Employee count by department
        Map<String,Long> list4=employees.stream().collect(Collectors.groupingBy((Employee::getDepartNames),Collectors.counting()));
        System.out.println(list4);


        //age less than 30
        List<Employee> list5=employees.stream().filter(employee -> employee.getAge()<30).toList();
        System.out.println(list5);

        //age between 26 to 30xccsaqq
        List<Employee> list6=employees.stream().filter(i->i.getAge()>26 || i.getAge()<30).toList();
        System.out.println(list6);

        //average age of male and female

        Map<String,Double> aveAge=employees.stream().
                collect(Collectors.groupingBy(Employee::getGender,Collectors.averagingInt(Employee::getAge)));
        System.out.println(aveAge);// not Understand

       // Department max count
        Map.Entry<String,Long> map=employees.stream().
                collect(Collectors.groupingBy(Employee::getDepartNames,Collectors.counting())).
                entrySet().stream().max(Map.Entry.comparingByValue()).get();
        System.out.println(map);

        //Employee from chennai and sorted by name
        List<Employee> list8=employees.stream().filter(i->i.getAddress().equals("Chennai")).sorted((i,j)->i.getName().compareTo(j.getName())).toList();
        System.out.println(list8);

        //average salary from each department
        Map<String,Double> map1=employees.stream().collect(Collectors.groupingBy(Employee::getDepartNames,Collectors.averagingDouble(Employee::getSalary)));
        System.out.println(map1);

        //Highest salary for each department
        Map<String, Optional<Employee>> map3=employees.stream().collect(Collectors.groupingBy(Employee::getDepartNames,Collectors.minBy(Comparator.comparing(Employee::getSalary))));
        System.out.println(map3);

        //Employee with sorted salary

        List<Employee> list9=employees.stream().sorted(Comparator.comparing(Employee::getSalary)).toList();
        System.out.println(list9);

        //Second highest salary






    }

}
