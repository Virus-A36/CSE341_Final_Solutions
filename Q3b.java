import java.util.*;

class Student implements Comparable<Student> {
    int id;

    Student(int id) {
        this.id = id;
    }

    public int compareTo(Student o) {
        return Integer.compare(this.id, o.id);
    }
}

public class Q3b {
    public static void main(String[] args) {
        Set<Student> set = new TreeSet<>();   // sorted + no duplicates
        set.add(new Student(105));
        set.add(new Student(101));
        set.add(new Student(103));
        set.add(new Student(102));
        set.add(new Student(101));            // duplicate, ignored
        set.add(new Student(103));            // duplicate, ignored

        System.out.println("Student IDs in sorted order:");
        StringJoiner sj = new StringJoiner(", ");
        for (Student s : set) sj.add(String.valueOf(s.id));
        System.out.println(sj);
    }
}
