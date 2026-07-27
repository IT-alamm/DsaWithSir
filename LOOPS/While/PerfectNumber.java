// package While;

public class PerfectNumber {

    public static boolean isPerfectNumber(int n) {
        int sum = 0;
        int original = n;
        for (int i = 1; i < n; i++) {
            if (n % i == 0) {
                int fact = i;
                sum += fact;
            }
        }
        return original == sum;
    }

    public static void printFactors(int n) {
        for (int i = 1; i < n; i++) {
            if (n % i == 0) {
                int fact1 = i;
                System.out.print(fact1 + " ");
            }
        }
        System.out.println();
    }

    public static void printFactors1(int n) {
        for (int i = 1; i * i < n; i++) {
            if (n % i == 0) {
                int fact1 = i;
                int fact2 = n / i;
                if (fact1 == fact2)
                    System.out.print(fact1 + " ");
                else
                    System.out.print(fact1 + " " + fact2 + " ");
            }
        }
    }

    public static int getFactorial(int n) {
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    public static boolean isStrong(int n) {
        int sum = 0;
        int original = n;
        while (n > 0) {
            int digit = n % 10;
            sum += getFactorial(digit);
            n /= 10;
        }
        return original == sum;
    }

    public static int findUnique(int[] arr) {
        int ans = 0;
        for (int i = 0; i < arr.length; i++) {
            ans = ans ^ arr[i];
        }
        return ans;
    }

    public static void movesZeroToEnd(int[] arr) {
        int j = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                arr[j++] = arr[i];
            }
        }

        while (j < arr.length) {
            arr[j++] = 0;
        }

        for (int x : arr) {
            System.out.print(x + " ");
        }
    }

    public static void main(String[] args) {
        int n = 28;
        System.out.println(isPerfectNumber(n));
        // System.out.println(getFactorial(n));
        System.out.println(isStrong(n));
        printFactors(n);
        printFactors1(n);
        System.out.println();

        int[] arr = { 5, 4, 4, 5, 3, 2, 2 };
        System.out.println(findUnique(arr));

        int[] arr1 = { 5, 0, 2, 0, 4, 0, 6 };
        movesZeroToEnd(arr1);
    }
}