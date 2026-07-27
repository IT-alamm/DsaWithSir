
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ReverseString {

    public static String reverseString(String s) {
        String result = "";
        String[] arr = s.split("\s+");

        for (String x : arr) {
            result = x + " " + result;
        }
        return result;
    }

    public static void printAnnagram(String s1, String s2) {

        if (s1.length() != s2.length())
            System.out.println("it is not a Annagram");

        char[] arr1 = s1.toCharArray();
        char[] arr2 = s2.toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        if (Arrays.equals(arr1, arr2)) {
            System.out.println("Both String is a annagram");
        } else {
            System.out.println("not a annagram");
        }

    }

    public static void printEven(int n) {
        while (n > 1) {
            n -= 2;
        }
        if (n == 0)
            System.out.println("Even");
        else
            System.out.println("odd");
    }

    public static boolean isUgly(int n) {
        if (n <= 0)
            return false;

        int[] factors = { 2, 3, 5 };

        for (int f : factors) {
            while (n % f == 0) {
                n /= f;
            }
        }
        return n == 1;
    }

    public static void main(String[] args) {
        String s = "hello world";
        System.out.println(reverseString(s));

        String s1 = "listen";
        String s2 = "silent";

        printAnnagram(s1, s2);

        printEven(12);

        Map<Character, Integer> hm = new ConcurrentHashMap<>();

        System.out.println(isUgly(40));

    }
}
