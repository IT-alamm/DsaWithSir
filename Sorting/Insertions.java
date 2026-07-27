public class Insertions {

    public static void printArray(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void printSelection(int arr[]) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            int min = arr[i];
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < min) {
                    min = arr[j];
                    minIndex = j;
                }
            }
            arr[minIndex] = arr[i];
            arr[i] = min;
        }

        printArray(arr);

    }

    public static void quickSort(int arr[], int start, int end) {

        if (start >= end) {
            return;
        }

        int pIdx = partition(arr, start, end);
        quickSort(arr, start, pIdx - 1);
        quickSort(arr, pIdx + 1, end);

    }

    public static int partition(int arr[], int start, int end) {

        // last elements
        int pivot = arr[end];
        int i = start - 1;

        for (int j = start; j < end; j++) {
            if (arr[j] <= pivot) {
                i++;
                // swap
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }

        int temp = arr[i + 1];
        arr[i + 1] = arr[end];
        arr[end] = temp;

        return i + 1;

    }

    public static int getFibb(int n) {
        if (n <= 1)
            return n;
        int n1 = 0, n2 = 1, n3 = 0;
        int i = 2;
        while (i <= n) {
            n3 = n1 + n2;
            n1 = n2;
            n2 = n3;
            i++;
        }

        return n3;
    }

    public static int factorial(int n) {
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }

        return fact;

    }

    public static boolean isPrime(int n) {
        if (n < 2)
            return false;
        if (n == 2 || n == 3)
            return true;
        else if (n % 2 == 0)
            return false;
        for (int i = 3; i * i <= n; i += 2) {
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

        public static boolean isPalindromeStr(String str) {
        int start = 0;
        int end = str.length() - 1;
        while (start <= end) {
            if (str.charAt(start) != str.charAt(end))
                return false;
            start++;
            end--;
        }
        return true;
    }

    public static void main(String[] args) {

        System.out.println("Main methods start......");

        int arr[] = { 13, 5, 21, 7, 6, 9, 11, 10 };

        printSelection(arr);

        quickSort(arr, 0, arr.length - 1);

        printArray(arr);

        System.out.println("\n" + "Main methods end......");

        // int n = 28;

        // System.out.println(getFibb(n));
        // System.out.println(factorial(n));


        // System.out.println(isPrime(n));

        int arr1[] = { 1, 2, 3, 2, 1 };
        System.out.println(isPalindrome(arr1));

        String str = "abaaba";
            System.out.println(isPalindromeStr(str));

    }
}
