// package While;

import java.util.Scanner;

public class Series {

    public static int seriesOfConsecutive(int n) {
        int sum = 0;
        int i = 1;
        while (i <= n) {
            sum = sum + i * (i + 1);
            i++;
        }

        return sum;
    }

    public static void main(String[] args) {

        // // Input numbers 1*2+2*3+3*4
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to find a series to be : ");
        int n = sc.nextInt();
        // System.out.println("Sum is : "+seriesOfConsecutive(n));

        // others way
        int a = 1;
        int result = 0;
        for (int i = 2; i <= n + 1; i++) {
            result += a * i;

            a = i;

        }
        System.out.println("result is : " + result);
    }

}
