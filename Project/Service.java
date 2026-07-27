public class Service {

    public void printAllEmployee(Employee[] employ) {
        for (Employee x : employ) {
            System.out.println(x);
        }
    }

    public void printAllAge(Employee[] employ) {
        int count = 0;
        for (Employee x : employ) {
            if (x.age > 30) {
                count++;
                System.out.println(x);
            }
        }
        // for (int i = 0; i < employ.length; i++) {
        // if (employ[i].age > 30) {
        // System.out.println(employ[i].namae);
        // count++;
        // }
        // }
        System.out.println("Total such count : " + count);
    }

    public void printBiggestAndSmallest(Employee[] employ) {
        Employee big = employ[0];
        Employee small = employ[0];

        for (Employee x : employ) {
            if (x.salary > big.salary) {
                big = x;
            } else if (x.salary < small.salary) {
                small = x;
            }
        }

        System.out.println("Highest Salary is : " + big);
        System.out.println("Lowest salary is : " + small);

    }
}
