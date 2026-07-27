// package DsaWithSir.ControlFlowStatement;

import java.util.Scanner;

public class PrimeBetween {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the range to find prime number : ");
        int n = sc.nextInt();

        System.out.println("Prime numbers between 1 and " + n + ":");

        for (int num = 2; num <= n; num++) {
            int count = 0;

            // Check divisors of num
            for (int i = 1; i <= num; i++) {
                if (num % i == 0) {
                    count++;
                }
            }

            if (count == 2) {
                System.out.print(num + " ");
            }
        }
    }
}



