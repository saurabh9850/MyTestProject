package ComparableAndComparator;


import java.util.*;

class Student implements Comparable<Student> {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public int compareTo(Student s) {
        return this.id - s.id;
    }

    @Override
    public String toString() {
        return id + " " + name;
    }
}

public class ComparableDemo {
    public static void main(String[] args) {
        List<Student> list = new ArrayList<>();
        list.add(new Student(3, "Saurabh"));
        list.add(new Student(1, "Ajay"));
        list.add(new Student(2, "Vijay"));
        list.add(new Student(4, "chavan"));
        list.add(new Student(6, "rahul"));
        list.add(new Student(5, "Manoj"));

        Collections.sort(list);

        for (Student s : list) {
            System.out.println(s);
        }
    }
}
