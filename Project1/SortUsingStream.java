// import java.util.*;

// class Employee {
//     int id;
//     String name;
//     double salary;

//     Employee(int id, String name, double salary) {
//         this.id = id;
//         this.name = name;
//         this.salary = salary;
//     }

//     public String getName() {
//         return name;
//     }

//     public double getSalary() {
//         return salary;
//     }

//     @Override
//     public String toString() {
//         return id + " - " + name + " - " + salary;
//     }
// }

// public class SortWithCollections {
//     public static void main(String[] args) {
//         List<Employee> employees = new ArrayList<>();

//         employees.add(new Employee(101, "Amit", 50000));
//         employees.add(new Employee(102, "Rohan", 60000));
//         employees.add(new Employee(103, "Neha", 55000));
//         employees.add(new Employee(104, "Rohan", 45000));
//         employees.add(new Employee(105, "Amit", 70000));

//         // // ✅ Sort by name descending, then salary ascending
//         // Collections.sort(
//         // employees,
//         // Comparator.comparing(Employee::getName, Comparator.reverseOrder())
//         // .thenComparing(Employee::getSalary)
//         // );

//         Collections.sort(employees, Comparator.comparing(Employee::getName, Comparator.reverseOrder())
//                 .thenComparingDouble(Employee::getSalary));

//         // 🔽 Print result
//         for (Employee e : employees) {
//             System.out.println(e);
//         }
//     }
// }



import java.util.*;
import java.util.stream.Collectors;

class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return id + " - " + name + " - " + salary;
    }
}

public class SortUsingStream {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
            new Employee(101, "Amit", 50000),
            new Employee(102, "Rohan", 60000),
            new Employee(103, "Neha", 55000),
            new Employee(104, "Rohan", 45000),
            new Employee(105, "Amit", 70000)
        );

        // ✅ Sort using Stream API
        List<Employee> sortedList = employees.stream()
            .sorted(
                Comparator.comparing((Employee e) -> e.name, Comparator.reverseOrder())
                          .thenComparing(e -> e.salary , Comparator.reverseOrder())
            )
            .collect(Collectors.toList());

            

        // 🔽 Print the sorted list
        sortedList.forEach(System.out::println);
    }
}
