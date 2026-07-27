import java.util.Arrays;
import java.util.HashMap;
import java.util.Stack;

public class Repeating {

    public static int lengthOfString(String s) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            count++;
        }
        return count;
    }

    public static int countNumericCount(String s) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch >= 48 && ch <= 57)
                count++;
        }
        return count;

    }

    public static void countChar(String s) {
        int sCount = 0;
        int uCount = 0;
        int lCount = 0;
        int splCount = 0;
        int nCount = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch >= 48 && ch <= 57)
                nCount++;
            else if (ch >= 65 && ch <= 90)
                uCount++;
            else if (ch >= 97 && ch <= 122)
                lCount++;
            else if (ch == 32)
                sCount++;
            else {
                splCount++;
            }
        }
        System.out.println("Space " + sCount);
        System.out.println("Uppercase " + uCount);
        System.out.println("Lowercase " + lCount);
        System.out.println("Numeric " + nCount);
        System.out.println("Special " + splCount);

    }

    public static String segrrigate(String s) {
        String alpha = "";
        String digit = "";
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch >= 48 && ch <= 57)
                digit += ch;
            else {
                alpha += ch;
            }
        }
        return alpha + digit;
    }

    public static boolean isVlidEmai(String email) {
        // String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
        // String regex = "[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+";
        String regex = "[A-Za-z0-9+_.-]+@gmail.com";

        return email.matches(regex);
    }

    public static boolean isVlidPassword(String password) {
        String regex = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@#$%^&+=!_])(?!.*\\s).{8,}$";
        return password.matches(regex);
    }

    public static void findUniqueNameOrDomain(String s) {
        String[] words = s.split("\s+");

        String unique = "";
        String domain = "";

        for (String w : words) {
            if (w.matches("[A-Z0-9]+"))
                unique = w;

            if (w.startsWith("www."))
                domain = w.substring(4); // www. हटाया
        }

        System.out.println("Unique ID : " + unique);
        System.out.println("Domain Name : " + domain);

    }

    public static String getDomainName(String s) {

        String domain = s.split("@")[1];
        return domain;
    }

    public static boolean isValidParenthesis(String s) {
        Stack<Character> st = new Stack<>();
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') {
                st.push(c);
            } else {
                if (st.isEmpty())
                    return false;
                char top = st.pop();
                if ((c == ')' && top != '(') || (c == '}' && top != '{') || (c == ']' && top != '['))
                    return false;
            }
        }
        return st.isEmpty();
    }

    public static void reverseArr(int[] nums) {
        int start = 0;
        int end = nums.length - 1;

        while (start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            end--;
            start++;
        }
        for (int num : nums) {
            System.out.print(num + " ");
        }
    }

    private static void quickSort1(int[] arr, int start, int end) {
        if (start < end) {
            int pi = partition(arr, start, end);
            quickSort1(arr, start, pi - 1);
            quickSort1(arr, pi + 1, end);
        }
    }

    private static int partition(int[] arr, int start, int end) {
        int pivot = arr[end];
        int i = start - 1;

        for (int j = start; j < end; j++) {
            if (arr[j] < pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[i + 1];
        arr[i + 1] = arr[end];
        arr[end] = temp;

        return i + 1;
    }

    public static void printLeapYear(int n) {
        if ((n % 400 == 0) || (n % 100 != 0 && n % 4 == 0))
            System.out.println(n + " is a leap year");
        else
            System.out.println(n + " is not a leap year");
    }

    public static boolean isSquare(int n) {
        for (int i = 1; i * i <= n; i++) {
            if (i * i == n)
                return true;
        }
        return false;
    }

    public static void printFibbonacci(int n) {
        if (n < 0) {
            System.out.println("Invald Input");
            return;
        }
        int n1 = 0;
        int n2 = 1;
        for (int i = 0; i < n; i++) {
            System.out.print(n1 + " ");
            int n3 = n1 + n2;
            n1 = n2;
            n2 = n3;
        }
    }

    public static int getFibbonacci(int n) {
        if (n <= 1) {
            return n;
        }
        int n1 = 0;
        int n2 = 1;
        for (int i = 1; i < n; i++) {
            int n3 = n1 + n2;
            n1 = n2;
            n2 = n3;
        }
        return n1;
    }

    public static boolean isIncreasing(int n) {
        int prev = 10;
        while (n > 0) {
            int digit = n % 10;
            if (digit >= prev) {
                return false;
            }
            n /= 10;
            prev = digit;
        }
        return true;
    }

    public static int getLCM(int a, int b, int c) {
        int LCM = 0;
        for (int i = 1;; i++) {
            if (i % a == 0 && i % b == 0 && i % c == 0) {
                LCM = i;
                break;
            }
        }
        return LCM;
    }

    public static int getHCF(int a, int b, int c) {
        int HCF = 1;
        int min = Math.min(a, Math.min(b, c));
        for (int i = 1; i <= min; i++) {
            if (a % i == 0 && b % i == 0 && c % i == 0) {
                HCF = i;
            }
        }
        return HCF;
    }

    public static String getHex(int n) {
        String hex = "";
        while (n > 0) {
            int digit = n % 16;
            if (digit < 10) {
                hex = digit + hex;
            } else {
                hex = (char) (digit + 55) + hex;
            }
            n /= 16;
        }
        return hex;
    }

    public static int getPermutation(int n, int r) {
        if (r > n) {
            System.out.println("not possible");
            return 0;
        }
        int perm = 1;
        for (int i = 0; i < r; i++) {
            perm = perm * (n - i);
        }
        return perm;
    }

    public static int getCombination(int n, int r) {
        if (r > n) {
            System.out.println("not possible");
            return 0;
        }
        int comb = 1;
        for (int i = 0; i < r; i++) {
            comb = comb * (n - i) / (i + 1);
        }
        return comb;
    }

    public static void pascalRow(int n) {
        int comb = 1;
        for (int i = 0; i <= n; i++) {
            System.out.print(comb + "  ");
            comb = comb * (n - i) / (i + 1);
        }
    }

    public static void printPascal(int n) {
        int space = n;
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j < space; j++) {
                System.out.print("  ");
            }
            pascalRow(i);
            space--;
            System.out.println("");
        }
    }

    public static int getCount(int n) {
        int count = 0;
        while (n > 0) {
            count++;
            n /= 10;
        }
        return count;
    }

    public static boolean isDissarium(int n) {
        int count = getCount(n);
        int original = n;
        double sum = 0;

        while (n > 0) {
            int digit = n % 10;
            sum = sum + Math.pow(digit, count--);
            n /= 10;
        }
        return original == sum;
    }

    public static void printDissarium(int n) {
        for (int i = 1; i <= n; i++) {
            if (isDissarium(i))
                System.out.print(i + " ");
        }
    }

    public static void countFreq(String s) {
        char[] arr = s.toCharArray();
        int[] freq = new int[26];

        for (char ch : arr) {
            freq[ch - 'a']++;
        }

        for (int i = 0; i < freq.length; i++) {
            if (freq[i] > 0) {
                System.out.println((char) (i + 'a') + " -> " + freq[i] + " times");
            }
        }
    }

    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        printArr(arr);
    }

    public static void printArr(int[] arr) {
        for (int x : arr) {
            System.out.print(x + " ");
        }
        System.out.println();
    }

    public static void selectionSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int min = arr[i];
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < min) {
                    min = arr[j];
                    minIdx = j;
                }
            }
            arr[minIdx] = arr[i];
            arr[i] = min;
        }
        printArr(arr);
    }

    public static void insertionSort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n - 1; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
        printArr(arr);
    }

    public static void mergeSort(int[] arr, int start, int end) {
        if (start < end) {
            int mid = start + (end - start) / 2;
            mergeSort(arr, start, mid);
            mergeSort(arr, mid + 1, end);
            merge(arr, start, mid, end);
        }
    }

    public static void merge(int[] arr, int start, int mid, int end) {
        int[] merged = new int[end - start + 1];
        int idx1 = start, idx2 = mid + 1, idx3 = 0;

        while (idx1 <= mid && idx2 <= end) {
            if (arr[idx1] > arr[idx2]) {
                merged[idx3++] = arr[idx2++];
            } else {
                merged[idx3++] = arr[idx1++];
            }
        }
        while (idx1 <= mid) {
            merged[idx3++] = arr[idx1++];
        }
        while (idx2 <= end) {
            merged[idx3++] = arr[idx2++];
        }

        for (int i = start, j = 0; j < merged.length; i++, j++) {
            arr[i] = merged[j];
        }
    }

    public static void printSubArrays(int[] arr) {
        int count = 0;
        for (int start = 0; start < arr.length; start++) {
            for (int end = start; end < arr.length; end++) {
                for (int i = start; i < end; i++) {
                    System.out.print("(" + arr[i] + "," + arr[i + 1] + ")");
                    count++;
                }
                System.out.println();
            }
        }
        System.out.println("Total count : " + count);
    }

    public static String removeVowel(String s) {
        // String result = ""; // 1
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch != 'a' && ch != 'e' && ch != 'i' && ch != 'o' && ch != 'u')
                // result =result + ch; // 1
                result.append(ch);
        }
        return result.toString();
    }

    public static int pivotIndex(int[] arr) {
        int tSum = 0;
        for (int num : arr) {
            tSum += num;
        }

        int lSum = 0;
        for (int i = 0; i < arr.length; i++) {
            tSum -= arr[i];

            if (tSum == lSum)
                return i;

            lSum += arr[i];
        }
        return -1;
    }

    public static int[] rearrangementArr(int[] arr) {
        int[] nums = new int[arr.length];
        int p = 0;
        int n = arr.length - 1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0) {
                nums[p++] = arr[i];
            } else {
                nums[n--] = arr[i];
            }
        }
        return nums;
    }

    public static int[] rearrangeAlterArr(int[] arr) {
        int[] nums = new int[arr.length];
        int index = 0;
        for (int x : arr) {
            if (x > 0)
                nums[index++] = x;
            else if (x < 0)
                nums[index++] = x;
        }
        return nums;
    }

    public static int[] nextGreater(int[] arr) {
        int n = arr.length;
        int[] ns = new int[n];
        Stack<Integer> st = new Stack<>();

        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && st.peek() <= arr[i]) {
                st.pop();
            }
            ns[i] = st.isEmpty() ? -1 : st.peek();
            st.push(arr[i]);
        }
        return ns;
    }

    public static void printSubarrays(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                for (int k = i; k <= j; k++) {
                    System.out.print("(" + arr[k] + ")");
                }
                System.out.println();
            }
        }
    }

    public static void printAllSubarrays(int[] arr) {
        int n = arr.length;

        for (int start = 0; start < n; start++) {
            for (int end = start; end < n; end++) {

                System.out.print("(");
                for (int k = start; k <= end; k++) {
                    System.out.print(arr[k]);
                    if (k < end)
                        System.out.print(",");
                }
                System.out.println(")");
            }
        }
    }

    public static void subsequences(int[] arr, int idx, int[] temp, int len) {

        if (idx == arr.length) {
            System.out.print("(");
            for (int i = 0; i < len; i++) {
                System.out.print(temp[i]);
                if (i < len - 1)
                    System.out.print(",");
            }
            System.out.println(")");
            return;
        }

        // include current element
        temp[len] = arr[idx];
        subsequences(arr, idx + 1, temp, len + 1);

        // exclude current element
        subsequences(arr, idx + 1, temp, len);
    }

    public static int maxSlidingSum(int[] arr, int k) {
        int windowSum = 0;
        int maxSum = 0;
        for (int i = 0; i < k; i++) {
            windowSum += arr[i];
        }
        maxSum = windowSum;

        for (int i = k; i < arr.length; i++) {
            windowSum = windowSum + arr[i] - arr[i - k];
            maxSum = Math.max(windowSum, maxSum);
        }
        return maxSum;
    }

    public static boolean isPowerOfTwo(int n) {

        while (n % 2 == 0) {
            n /= 2;
        }
        return n == 1;
    }

    public static void printPowerTwo(int n) {
        for (int i = 1; i <= n; i++) {
            if (isPowerOfTwo(i))
                System.out.print(i + " ");
        }
    }

    public static boolean isPowerOfThree(int n) {

        while (n % 3 == 0) {
            n /= 3;
        }
        return n == 1;
    }

    public static void pritnPowerOfThree(int n) {
        for (int i = 1; i <= n; i++) {
            if (isPowerOfThree(i))
                System.out.print(i + " ");
        }
    }

    public static void printAnnagram(String s1, String s2) {
        if (s1.length() != s2.length()) {
            System.out.println("Not possible");
            return;
        }

        char[] arr1 = s1.toLowerCase().toCharArray();
        char[] arr2 = s2.toLowerCase().toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        if (Arrays.equals(arr1, arr2)) {
            System.out.println(s1 + " , " + s2 + " is a valid annagram");
        } else {
            System.out.println(" Not Possible...");
        }

    }

    public static boolean isPannagram(String s) {
        s = s.toLowerCase();
        int[] freq = new int[26];
        int count = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch >= 97 && ch <= 122) {
                if (freq[ch - 'a']++ == 0)
                    count++;
                freq[ch - 'a']++;
            }
        }

        return count == 26;
    }

    public static int getFibbonacci1(int n) {
        if (n <= 1) {
            return n;
        }

        int n1 = 0;
        int n2 = 1;
        int n3 = 0;

        for (int i = 1; i <= n; i++) {
            n3 = n1 + n2;
            n1 = n2;
            n2 = n3;
        }
        return n1;
    }

    public static void printFibbonacci12(int n) {
        for (int i = 0; i <= n; i++) {
            int fibb = getFibbonacci1(i);
            System.out.print(fibb + " ");
        }
    }

    public static void divisibleBy7(int n) {
        if (n % 10 == 0)
            System.out.println(n + " is a divisible by 7 and multiple of 7");
        else
            System.out.println("Not a divisible by 7");
    }

    public static void lastDigit(int n) {
        if (n % 10 == 7 && n % 7 == 0)
            System.out.println(n + "'s is a Last digit  is  7 and multiple of 7");
        else
            System.out.println("Not a lst digit  by 7");
    }

    public static void pritnFreqArr1(int[] arr) {
        int n = arr.length;

        for (int i = 0; i < n; i++) {
            int count = 1;
            for (int j = i + 1; j < n; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                    arr[j] = arr[n - 1];
                    n--;
                    j--;
                }
            }
            System.out.println(arr[i] + " is a " + count + " times");
        }
    }

    public static void printFreq(int[] arr) {
        int n = arr.length;
    }

    public static String printNumber(String s) {

        String result = s;

        for (int i = s.length() - 2; i >= 0; i--) {
            char ch = s.charAt(i);
            result += ch;
        }

        return result;
    }

    public static String printSeries(int n) {
        String result = n + "";
        while (n > 10) {
            int digit = n / 10;
            if (digit >= 100 && digit <= 999) {
                int rem = digit % 10;
                result += rem;
            } else if (digit >= 10 && digit <= 99) {
                int rem = digit % 10;
                result += rem;
            } else {
                int rem = digit % 10;
                result += rem;
            }
            n /= 10;
        }
        return result;
    }

    public static void print(int n) {
        if (n == 0) {
            return;
        }
        System.out.print(n + " ");
        print(n - 1);

    }

    public static int minimumProduct(int[] arr) {
        int n = arr.length;
        int m = 3;
        int minProduct = Integer.MAX_VALUE;

        for (int i = 0; i < n - m; i++) {
            int product = arr[i] * arr[i + m - 1];
            minProduct = Math.min(product, minProduct);
        }
        return minProduct;
    }

    public static int factorialNum(int n) {
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    public static boolean isStrongNumber(int n) {
        int org = n;
        int sum = 0;

        while (n != 0) {
            int digit = n % 10;
            sum += factorialNum(digit);
            n /= 10;
        }

        return sum == org;
    }

    public static int[] twoSum2(int[] arr, int target) {
        HashMap<Integer, Integer> hm = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
                int compliment = target - arr[i];
               if(hm.containsKey(compliment)){
                return new int[] { hm.get(compliment) ,i};
               }
               hm.put(arr[i], i);
        }
        return new int[] {-1,-1};
    }


    public static int getCount123(int n){
        int count = 0;
        while(n!=0){
            count++;
            n /= 10;
        }
        return count;
    }

    public static void main(String[] args) {
        String s = "Somethi@#4 Hng56789";
        System.out.println(lengthOfString(s));
        System.out.println(countNumericCount(s));

        countChar(s);
        String s1 = "a4cdx37d2b";
        System.out.println(segrrigate(s1));

        String email = "ma9788181@gmail.com";
        if (isVlidEmai(email)) {
            System.out.println("Vaild");
        } else {
            System.out.println("InValid");
        }

        String password = "Alam4321@";
        if (isVlidPassword(password)) {
            System.out.println("Vaild");
        } else {
            System.out.println("InValid");
        }

        String s2 = "We thank ABCDE1234F for visiting us and buying products item. For more offers, visit us at www.amazon.com";
        findUniqueNameOrDomain(s2);

        System.out.println(getDomainName(email));

        String s3 = "(([{{}}]))";
        System.out.println(isValidParenthesis(s3));

        int[] arr = { 2, 12, 34, 45, 23, 56, 45, 34, 65 };
        // reverseArr(arr);
        int start = 0;
        int end = arr.length - 1;

        // quickSort1(arr, start, end);
        // for (int num : arr) {
        // System.out.print(num + " ");
        // }
        System.out.println();
        int n = 1900;
        printLeapYear(n);

        System.out.println(isSquare(100));

        printFibbonacci(5);
        System.out.println();
        System.out.println(getFibbonacci(5));

        System.out.println(isIncreasing(123456767));

        System.out.println(getLCM(12, 40, 30));

        System.out.println(getHCF(4, 28, 140));

        System.out.println(getHex(1010));

        System.out.println(getPermutation(3, 4));

        System.out.println(getCombination(3, 2));

        // pascalRow(5);

        printPascal(5);

        System.out.println(getCount(n));

        System.out.println(isDissarium(588));

        printDissarium(1000);

        System.out.println();

        countFreq("alam");

        // bubbleSort(arr);
        // selectionSort(arr);
        // insertionSort(arr);
        mergeSort(arr, start, end);
        printArr(arr);
        printSubArrays(arr);

        String str = "mahtab alam";
        System.out.println(removeVowel(str));

        int[] nums = { 1, 7, 3, 6, 5, 6 };
        System.out.println(pivotIndex(nums));

        int[] nums1 = { 3, -3, -3, -9, 5, -6, 1, -4, 8, 7 };
        System.out.println(Arrays.toString(rearrangementArr(nums1)));

        System.out.println(Arrays.toString(rearrangeAlterArr(nums1)));

        int nums2[] = { 6, 8, 0, 1, 3 };
        System.out.println(Arrays.toString(nextGreater(nums2)));

        // printSubarrays(nums2);

        printAllSubarrays(nums2);

        System.out.println("+==================================================+");

        int[] arr3 = { 1, 2, 3 };
        int[] temp = new int[arr3.length];

        subsequences(arr3, 0, temp, 0);

        System.out.println();

        int[] arr4 = { 2, 1, 5, 1, 3, 2, 1, 2, 3, 1, 1, 2, 3, 1 };
        System.out.println(maxSlidingSum(arr4, 2));

        System.out.println(isPowerOfTwo(20));

        printPowerTwo(500);
        System.out.println();
        pritnPowerOfThree(500);
        System.out.println();
        printAnnagram("silentm", "listen");

        String str6 = "The qqquick brown fox jumps over the lazy dogg gggggg";

        if (isPannagram(str6)) {
            System.out.println("Pangram");
        } else {
            System.out.println("Not Pangram");
        }

        System.out.println(getFibbonacci1(6));

        printFibbonacci12(40);

        System.out.println();
        divisibleBy7(217);

        lastDigit(77);

        pritnFreqArr1(arr4);

        printPascal(5);

        System.out.println(printNumber("6353"));

        System.out.println(printSeries(5360));

        print(10);

        System.out.println();

        int[] arr5 = { 3, 7, 2, 5, 8 };

        System.out.println(minimumProduct(arr5));

        System.out.println(isStrongNumber(145));

        int[] arr6 = {1,2,5,7,11};
        int[] two = twoSum2(arr6,9);
        for(int x : two){
            System.out.print(x +" ");
        } 
        System.out.println();

        System.out.println(getCount123(-123));
    }
}
