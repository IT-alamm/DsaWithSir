public class Employee1 {
    String namae;
    int id;
    int age;
    double salary;

    public Employee1() {
        
    }

    public Employee1(int age, int id, String namae, double salary) {
        this.age = age;
        this.id = id;
        this.namae = namae;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee [namae=" + namae + ", id=" + id + ", age=" + age + ", salary=" + salary + "]";
    }

}