import java.util.ArrayList;

public class Driver {
    public static void main(String[] args) {

         ArrayList<Employee> em = new ArrayList<>();
        
      Employee e1=new Employee(32, 133, "Sohan", 35274.6);
      Employee e2=new Employee(23, 123, "Mohan", 32574.6);
      Employee e3=new Employee(39, 143, "Rohan", 65274.6);
      Employee e4=new Employee(82, 153, "Johan", 85274.6);
      Employee e5=new Employee(52, 163, "Jack", 30274.6);
      Employee e6=new Employee(34, 173, "Doe", 39974.6);
      Employee e7=new Employee(39, 183, "Heera", 25274.6);
      Employee e8=new Employee(58, 193, "Meena", 45274.6);
      Employee e9=new Employee(39, 103, "Sahil", 15274.6);
      Employee e10=new Employee(30, 111, "Sumit", 95274.6);

      Employee[] employ = {e1,e2,e3,e4,e5,e6,e7,e8,e9,e10};

      Service service=new Service();

      System.out.println("==========================Q1=========================");
      System.out.println("Print All Employee");
      service.printAllEmployee(employ);

      System.out.println("==========================Q2=========================");

      System.out.println("Print all employeee of age > 30 ");

      service.printAllAge(employ);

      System.out.println("==========================Q3=========================");


      service.printBiggestAndSmallest(employ);



      System.out.println("==========================Q4=========================");



    }
}
