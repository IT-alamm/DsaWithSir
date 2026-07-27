import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class Practice1 {

    public static boolean isPrime(int n) {
        if (n < 2)
            return false;
        else if (n == 2 || n == 3)
            return true;
        else if (n % 2 == 0)
            return false;

        for (int i = 5; i < n; i += 2) {
            if (n % i == 0)
                return false;
        }
        return true;
    }

    public static boolean isPalindrome(int[] arr) {
        int start = 0;
        int end = arr.length - 1;

        while (start < end) {
            if (arr[start] != arr[end])
                return false;
            start++;
            end--;
        }
        return true;
    }

    public static int getFibbonacci(int n) {
        int a = 0, b = 1;
        int c = 0;

        for (int i = 1; i <= n; i++) {
            c = a + b;
            a = b;
            b = c;
        }
        return a;
    }

    public static int binarySearch(int[] arr, int key) {
        int start = 0;
        int end = arr.length - 1;
        while (start <= end) {
            int mid = (start + end) / 2;
            if (arr[mid] == key)
                return mid;
            else if (arr[mid] < key)
                start = mid + 1;
            else
                end = mid - 1;
            start++;
            end--;

        }
        return -1;
    }

    public static void countEachWord(String s) {
        s = s.trim();
        if (s.isEmpty()) {
            System.out.println("Word not found");
            return;
        }
        String[] words = s.split("\s+");
        Map<String, Integer> hm = new HashMap<>();

        for (String word : words) {
            if (hm.containsKey(word))
                hm.put(word, hm.get(word) + 1);
            else
                hm.put(word, 1);
        }

        for (String key : hm.keySet()) {
            System.out.println(key + " -> " + hm.get(key));
        }
    }

    public static boolean isValidParenthesis12(String s) {
        Stack<Character> st = new Stack<>();
        char[] arr = s.toCharArray();
        for (char ch : arr) {
            if (ch == '(' || ch == '{' || ch == '[')
                st.push(ch);
            else {
                if (st.isEmpty())
                    return false;
                char top = st.pop();

                if ((ch == ')' && top != '(') ||
                        (ch == '}' && top != '{') ||
                        (ch == ']' && top != '['))
                    return false;
            }
        }
        return st.isEmpty();
    }

    public static int getSum(int a, int b) {
        while (b != 0) {
            int carry = (a & b) << 1;
            a = a ^ b;
            b = carry;
        }
        return a;
    }

    public static String removeCharacter(String s1, String s2) {
        String result = "";
        for (char ch : s1.toCharArray()) {
            if (s2.indexOf(ch) == -1)
                result += ch;
        }
        return result;
    }

    public static String removeAllCharOtherThanAlpha(String s) {
        String result = "";

        for (char ch : s.toCharArray()) {
            if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z'))
                result += ch;
        }
        return result;
    }

    public static String[] smallestAndLargestWord(String s) {
        String[] arr = s.split("\s+");
        String smallest = arr[0];
        String largest = arr[0];

        for (String word : arr) {
            if (word.length() < smallest.length()) {
                smallest = word;
            }

            if (word.length() > largest.length()) {
                largest = word;
            }
        }
        return new String[] { smallest, largest };
    }

    public static int romanToInt(String s) {
        HashMap<Character, Integer> hm = new HashMap<>();
        hm.put('I', 1);
        hm.put('V', 5);
        hm.put('X', 10);

        hm.put('L', 50);

        hm.put('C', 100);
        hm.put('D', 500);
        hm.put('M', 1000);

        int total = 0;

        for (int i = 0; i < s.length(); i++) {
            int current = hm.get(s.charAt(i));

            if (i < s.length() - 1 && current < hm.get(s.charAt(i + 1)))
                total -= current;
            else
                total += current;
        }
        return total;
    }

    public static char mostFrequentChar(String s) {
        HashMap<Character, Integer> hm = new HashMap<>();

        for (char ch : s.toCharArray()) {
            hm.put(ch, hm.getOrDefault(ch, 0) + 1);
        }

        int maxCount = 0;
        char mxChar = s.charAt(0);

        for (char ch : hm.keySet()) {
            if (hm.get(ch) > maxCount) {
                maxCount = hm.get(ch);
                mxChar = ch;
            }

        }
        return mxChar;
    }

    public static void reverseAnArray(int[] arr) {
        int start = 0;
        int end = arr.length - 1;

        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }

        for (int x : arr) {
            System.out.print(x + " ");
        }
        System.out.println();
    }

    public static void removeDuplicatesInSortedArray(int[] arr) {
        int j = 0;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] != arr[j]) {
                j++;
                arr[j] = arr[i];
            }
        }

        for (int i = 0; i < j; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

    }

    public static boolean isSorted(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[i - 1])
                return false;
        }
        return true;
    }

    public static void removeDuplicartes(int[] arr){
        int j = 0;
        for(int i = 1; i<arr.length; i++){
            if(arr[i] != arr[j]){
                j++;
                arr[j] = arr[i];
            }
        }
    }

    public static void main(String[] args) {
        System.out.println(isPrime(9));
        int[] arr = { 1, 2, 3, 2, 1 };

        System.out.println(isPalindrome(arr));

        System.out.println(getFibbonacci(3));

        int[] arr1 = { 1, 4, 5, 7, 9, 22, 75 };
        System.out.println(binarySearch(arr1, 22));

        String s = "This is a test this Test";
        countEachWord(s);

        String s1 = "({})[]";
        System.out.println(isValidParenthesis12(s1));

        String str = "agdfgad2131@zz";
        System.out.println(removeAllCharOtherThanAlpha(str));

        String s2 = "Hello bhai what your name mahtab are you sure";
        String[] result = smallestAndLargestWord(s2);
        for (String word : result) {
            System.out.print(word + " ");
        }

        System.out.println();

        String s3 = "XC";
        System.out.println(romanToInt(s3));

        String s4 = "aaabcaadaa";
        System.out.println(mostFrequentChar(s4));

        int[] arr3 = { 1, 4, 52, 5, 3, 7, 4, 8, 6, 9, 4 };
        reverseAnArray(arr3);

        int[] arr4 = { 1, 2, 3, 3, 4, 4, 5, 55, 5, 5, 9, 9, 10 };
        int[] arr5 = { 3, 1, 1, 3, 5, 5, 4, 4, 3, 2 };
        removeDuplicatesInSortedArray(arr5);

    }
}
