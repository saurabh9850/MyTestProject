package ComparableAndComparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

class Employee{
    int id;
    String name;
    double salary;
    Employee(int id,String name,double salary){
        this.id=id;
        this.name=name;
        this.salary=salary;

    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", salary=" + salary +
                '}';
    }
}
public class Comparator2Demo {
    public static void main(String[] args) {
        ArrayList<Employee> list=new ArrayList<>();
        list.add(new Employee(45,"saurabh",1233.6));
        list.add(new Employee(55,"viaj",1933.6));
        list.add(new Employee(89,"ram",1293.6));
        list.add(new Employee(54,"ajay",1263.6));
        list.add(new Employee(1,"rambhau",223.6));

        Collections.sort(list, new Comparator<Employee>() {
            @Override
            public int compare(Employee o1, Employee o2) {
                return o1.name.compareTo(o2.name);
            }
        });
        System.out.println(list);
//        Collections.sort(list, new Comparator<Employee>() {
//            @Override
//            public int compare(Employee o1, Employee o2) {
//                return o1.id-o2.id;
//            }
//        });
        System.out.println(list);
        Collections.sort(list, new Comparator<Employee>() {
            @Override
            public int compare(Employee o1, Employee o2) {
                return Double.compare(o1.salary,o2.salary);
            }
        });
        System.out.println(list);
        list.sort((o1,o2)->o1.id-o2.id);
        System.out.println(list);

    }

}
