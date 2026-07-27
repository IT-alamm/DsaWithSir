import java.util.Scanner;

public class Prime {

    public static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        } else if (n == 2 || n == 3) {
            return true;
        } else if (n % 2 == 0) {
            return false;
        }
        for (int i = 3; i * i <= n; i += 2) {

            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isParime1(int n) {

        if (n < 2) {
            return false;
        }

        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number : ");
        int n = sc.nextInt();
        System.out.println(isPrime(n));

        System.out.println(isParime1(n));

        // For range
        int count = 0;

        for (int i = 1; i <= n; i++) {
            if (isPrime(i)) {
                count++;
                System.out.print(i + " ");
            }
        }

        System.out.println("Total count is : " + count);

        int count1 = 0;

        for (int i = 1; i <= n; i++) {
            if (isParime1(i)) {
                count1++;
                System.out.print(i + " ");
            }
        }

        System.out.println("Total count is : " + count1);

        // kth prime
        int k = 5;
        int count2 = 0;

        for (int i = 1;; i++) {
            if (isPrime(i)) {
                count2++;
            }
            if (count2 == k) {
                System.out.println(i);
                break;
            }
        }

        // alternate prime

        int count3 = 0;

        for (int i = 1; i <= n; i++) {

            if (isPrime(i)) {
                if (count3 % 2 == 0) { // pick alternate
                    System.out.print(i + " ");
                }
                count3++;
            }

        }
    }
}
