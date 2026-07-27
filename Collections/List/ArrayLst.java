import java.util.*;

class Employee {
    String name;
    int salary;

    Employee(String n, int s) {
        name = n;
        salary = s;
    }

    public String toString() {
        return name + " : " + salary;
    }
}

class ArrayLst {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("John", 40000));
        employees.add(new Employee("Alice", 40000));
        employees.add(new Employee("Alice", 50000));
        employees.add(new Employee("Bob", 50000));

        employees.sort(Comparator.comparing((Employee e) -> (e.name)).thenComparing(e -> -e.salary));
        employees.forEach(System.out::println);
    }
}