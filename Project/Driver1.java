import java.util.ArrayList;
import java.util.Collections;

public class Driver1 {

    public static void main(String[] args) {
        ArrayList<Employee1> em = new ArrayList<>();

        Employee1 e1 = new Employee1(32, 133, "Sohan", 35274.6);
        Employee1 e2 = new Employee1(23, 123, "Mohan", 32574.6);
        Employee1 e3 = new Employee1(39, 143, "Rohan", 65274.6);
        Employee1 e4 = new Employee1(82, 153, "Johan", 85274.6);
        Employee1 e5 = new Employee1(52, 163, "Jack", 30274.6);
        Employee1 e6 = new Employee1(34, 173, "Doe", 39974.6);
        Employee1 e7 = new Employee1(39, 183, "Heera", 25274.6);
        Employee1 e8 = new Employee1(58, 193, "Meena", 45274.6);
        Employee1 e9 = new Employee1(39, 103, "Sahil", 15274.6);
        Employee1 e10 = new Employee1(30, 111, "Sumit", 95274.6);

        Employee1[] employee = {e1,e2,e3,e4,e5,e6,e7,e8,e9,e10};

        for(Employee1 e : employee){
            em.add(e);
        }

        System.out.println(em);

        Collections.sort(em, (a,b)-> a.namae.compareTo(b.namae));

        for(Employee1 x : em){
            System.out.println(x);
        }
    }
}
