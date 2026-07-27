import java.util.Arrays;

public class StringPorgram {

    public static String reverseString(String s) {
        String words[] = s.split("\s+");
        String reverse = "";
        for (String word : words) {
            // reverse = new StringBuilder(word).reverse().toString()+" "+ reverse ;
            reverse = word + " " + reverse;
        }
        return reverse;
    }

    public static void countFreq(String s) {
        int[] freq = new int[26];
        String str = s.toLowerCase();
        for (char ch : str.toCharArray()) {
            if (ch != ' ')
                freq[ch - 'a']++;
        }
        for (int i = 0; i < freq.length; i++) {
            if (freq[i] > 0) {
                System.out.println((char) (i + 'a') + " ->" + freq[i]);
            }
        }
    }

    public static String removeDuplicateLetters(String s) {
        String result = "";
        for (char ch : s.toCharArray()) {
            if (result.indexOf(ch) == -1) {
                result = result + ch;
            }
        }
        return result;
    }

    public static int sumOfNumberInString(String s) {
        int sum = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (Character.isDigit(ch))
                // sum = sum + (ch - '0'); //1st way
                sum += Character.getNumericValue(ch);
        }
        return sum;
    }

    public static void removeDuplicatesArray(int[] arr) {
        int n = arr.length;

        for (int i = 0; i < n; i++) {
            int count = 0;
            for (int j = 0; j < i; j++) {
                if (arr[i] == arr[j])
                    count++;
            }

            if (count == 0) {
                System.out.print(arr[i] + " ");
            }
        }
    }

    public static int[] removeDuplicatesArray1(int[] arr) {
        int n = arr.length;
        int[] arr1 = new int[n];
        int k = 0;
        for (int i = 0; i < n; i++) {
            int count = 0;
            for (int j = 0; j < i; j++) {
                if (arr[i] == arr[j])
                    count++;
            }

            if (count == 0) {
                arr1[k++] = arr[i];
            }
        }
        return Arrays.copyOf(arr1, k);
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

    public static int getCount(int n) {
        int count = 0;
        while (n > 0) {
            count++;
            n /= 10;
        }
        return count;
    }

    public static boolean isDisaarium(int n) {
        int count = getCount(n);
        int original = n;
        int sum = 0;

        while (n > 0) {
            sum += Math.pow(n % 10, count--);
            n /= 10;
        }

        return original == sum;
    }

    public static boolean isArmstrong(int n) {
        int count = getCount(n);
        int original = n;
        int sum = 0;

        while (n > 0) {
            sum += Math.pow(n % 10, count);
            n /= 10;
        }

        return original == sum;
    }

    public static int linearSearch(int[] arr, int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                return i;
            }
        }
        return -1;
    }

    public static int binarySearch(int[] arr, int key) {
        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {
            int mid = start + (start - end) / 2;
            if (arr[mid] == key) {
                return mid;
            } else if (arr[mid] > key) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return -1;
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

        for (int x : arr) {
            System.out.print(x + " ");
        }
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

        for (int x : arr) {
            System.out.print(x + " ");
        }
    }

    public static void insertionSort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }

        for (int x : arr) {
            System.out.print(x + " ");
        }

    }

    public static boolean isPrime(int n) {
        if (n < 2)
            return false;
        else if (n == 2 || n == 3)
            return true;
        else if (n % 2 == 0)
            return false;

        return true;

    }

    public static String sortString(String s) {
        char[] arr = s.toCharArray();
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    char temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        return new String(arr);
    }

    public static int[] mergedArr(int[] arr1, int[] arr2) {
        int n = arr1.length;
        int m = arr2.length;

        int[] merged = new int[n + m];
        int i = 0, j = 0, k = 0;
        while (i < n && j < m) {
            if (arr1[i] > arr2[j])
                merged[k++] = arr2[j++];
            else
                merged[k++] = arr1[i++];
        }
        while (i < n)
            merged[k++] = arr1[i++];
        while (j < m)
            merged[k++] = arr2[j++];

        return merged;
    }

    public static void printPascalRow(int n) {
        int comb = 1;

        for (int i = 0; i <= n; i++) {
            System.out.print(comb + "  ");
            comb = comb * (n - i) / (i + 1);
        }
    }

    public static void printPascalTriangle(int n) {
        int space = n;

        for (int i = 0; i <= n; i++) {

            for (int j = 0; j < space; j++) {
                System.out.print("  ");
            }

            printPascalRow(i);

            space--;
            System.out.println();
        }
    }

    public static void main(String[] args) {
        String s = "java is good";
        System.out.println(reverseString(s));
        countFreq(s);
        String s1 = "letters";
        System.out.println(removeDuplicateLetters(s1));

        String s2 = "a8c88cvd";
        System.out.println(sumOfNumberInString(s2));

        int[] arr = { 1, 2, 3, 4, 3, 2, 1, 2, 3, 4, 5 };
        // removeDuplicatesArray(arr);

        int result[] = removeDuplicatesArray1(arr);
        System.out.println();
        for (int x : result) {
            System.out.print(x + " ");
        }
        System.out.println();

        int[] arr2 = { 1, 3, 2, 3, 1 };

        System.out.println(isPalindrome(arr2));

        // System.out.println(getCount(124));

        int range = 1000;
        for (int i = 0; i <= range; i++) {
            if (isDisaarium(i)) {
                System.out.print(i + " ");
            }
        }

        System.out.println();

        for (int i = 0; i <= range; i++) {
            if (isArmstrong(i)) {
                System.out.print(i + " ");
            }
        }

        System.out.println();

        // int idx = linearSearch(arr,3);
        // if(idx == -1){
        // System.out.println("Elemnt not found");
        // }else{
        // System.out.println("Elemnt found at "+ idx + " index");
        // }

        // int[] arr4 = { 2, 3, 5, 7, 9, 11 };
        // int idx1 = binarySearch(arr4, 5);
        // if (idx1 == -1) {
        // System.out.println("Elemnt not found");
        // } else {
        // System.out.println("Elemnt found at " + idx1 + " index");
        // }

        bubbleSort(arr);

        System.out.println();

        int arr5[] = { 34, 5, 2, 67, 3, 74, 4, 77, 3 };
        // selectionSort(arr5);

        System.out.println();

        int arr6[] = { 34, 5, 2, 67, 3, 74, 4, 77, 3 };
        insertionSort(arr6);

        String s3 = "fdjkaf";
        System.out.println();
        System.out.println(sortString(s3));

        int[] arr8 = { 1, 3, 5, 7, 9, 11 };
        int[] arr7 = { 2, 4, 6, 8, 10, 12, 14, 15, 16, 17, 18 };

        int[] result3 = mergedArr(arr7, arr8);
        for (int x : result3) {
            System.out.print(x + " ");
        }

        System.out.println();

        int n = 5;
        printPascalRow(2);

        System.out.println();

        printPascalTriangle(5);

    }
}
