
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Employee {
    int id;
    String name;
    double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + ", toString()=" + super.toString()
                + "]";
    }

    public static void main(String[] args) {
        List<Employee> list = new ArrayList<>();
        list.add(new Employee(22, "alam", 534678));
        list.add(new Employee(33, "saif", 534678));
        list.add(new Employee(22, "alam", 23));
        list.add(new Employee(43, "mahtab", 534678));

        // 1st way
        // Collections.sort(list, new Comparator<Employee>() {
        // public int compare(Employee e1, Employee e2) {
        // return e2.name.compareTo(e1.name);
        // }
        // });

        // 2nd way
        // Collections.sort(list, (Employee e1, Employee e2) ->
        // e2.name.compareTo(e1.name));

        // 3rd way
        Collections.sort(list,
                Comparator
                        .comparing((Employee e) -> e.name)
                        .thenComparing(e -> e.id)
                        .thenComparing(e -> e.salary));

        for (Employee e1 : list) {
            System.out.println(e1.name + " " + e1.id + " " + e1.salary);
        }

    }
}
