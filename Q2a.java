class Student<T1, T2, T3> {
    private T1 id;
    private T2 name;
    private T3 cgpa;

    Student(T1 id, T2 name, T3 cgpa) {
        this.id = id;
        this.name = name;
        this.cgpa = cgpa;
    }

    void display() {
        System.out.println("Student ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("CGPA: " + cgpa);
    }
}

public class Q2a {
    public static void main(String[] args) {
        Student<Integer, String, Double> s = new Student<>(101, "Arif", 3.75);
        s.display();
    }
}
