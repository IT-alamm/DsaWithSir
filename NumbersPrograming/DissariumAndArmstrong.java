
import java.util.Scanner;

public class DissariumAndArmstrong {

    public static int getCount(int n) {
        int count = 0;
        while (n > 0) {
            count++;
            n /= 10;
        }
        return count;
    }

    public static int getPower(int a, int b) {
        int pow = 1;
        for (int i = 1; i <= b; i++) {
            pow = pow * a;
        }
        return pow;
    }

    public static boolean isDissarium(int n) {
        int count = getCount(n);
        int original = n;
        int sum = 0;

        while (n > 0) {
            sum = sum + getPower(n % 10, count--);
            n /= 10;
        }

        return sum == original;

    }

    public static boolean isAramstrong(int n) {
        int count = getCount(n);
        int sum = 0;
        int original = n;

        while (n > 0) {
            sum +=Math.pow(n % 10, count);
            n /= 10;
        }

        return original == sum;
    }

    public static boolean isHappy(int n) {

        while (n > 9) {
            int sum = 0;
            while (n > 0) {
                int digit = n % 10;
                sum = sum + digit * digit;
                n /= 10;
            }
            n = sum;
        }

        return n == 1 || n == 7;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int n = sc.nextInt();

        System.out.println(getCount(n));

        // System.out.println(getPower(a, b));

        int count = 0;

        // for (int i = 1; i <= n; i++) {
        //     if (isDissarium(i)) {
        //         System.out.print(i + " ");
        //         count++;
        //     }

        // }

        // System.out.println("\n Total count : " + count);

        for (int i = 1; i <= n; i++) {
            if (isAramstrong(i)) {
                System.out.print(i + " ");
                count++;
            }

        }

        // System.out.println("\n Total count : " + count);

        // System.out.println(isAramstrong(n));

        // for (int i = 1; i <= n; i++) {
        //     if (isHappy(i)) {
        //         System.out.print(i + " ");
        //     }

        // }

        // System.out.println("happy number is : " + isHappy(n));

    }

}
