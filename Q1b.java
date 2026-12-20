import java.util.LinkedList;

class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public String toString() {
        return "Employee{id=" + id + ", name=" + name + ", salary=" + salary + "}";
    }
}

public class Q1b {
    public static void main(String[] args) {
        LinkedList<Employee> list = new LinkedList<>();
        list.add(new Employee(1, "Anika", 50000));
        list.add(new Employee(2, "Fahim", 55000));
        list.add(new Employee(3, "Rahim", 60000));
        list.add(new Employee(4, "Karim", 45000));
        list.add(new Employee(5, "Sadia", 70000));

        list.removeFirst();                                      // remove first
        System.out.println("Last employee: " + list.getLast());  // show last without removing
    }
}
