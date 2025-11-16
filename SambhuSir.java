import java.util.ArrayList;
import java.util.NoSuchElementException;

public class SambhuSir {

    public static void displayArr(int[] arr) {
        for (int x : arr) {
            System.out.print(x + " ");
        }
        System.out.println();
    }

    public static void swap(int[] a, int[] b) {
        int[] temp = a;
        a = b;
        b = temp;
    }

    public static void printLengthString(String[] arr) {

        for (String x : arr) {
            System.out.println(x + " length of the string : " + x.length());
        }

    }

    public static void printLargest(String[] arr) {
        String largest = arr[0];
        for (String x : arr) {
            if (x.length() > largest.length())
                largest = x;
        }

        System.out.println(largest);

    }

    public static void printAndCountEven(String[] arr) {
        int count = 0;
        for (String x : arr) {
            if (x.length() % 2 == 0)
                System.out.println(x + " ");
            count++;

        }

        System.out.println(count);

    }

    public static void originalToResultant6(int arr[]) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sum - arr[i];
        }

        displayArr(arr);

    }

    public static int[] runningSum7(int[] nums) {

        for (int i = 1; i < nums.length; i++) {
            nums[i] += nums[i - 1];
        }
        return nums;
    }

    public static int maxConsecutive13(int nums[]) {
        int tempCount = 0;
        int finalCount = 0;

        for (int x : nums) {
            if (x == 1) {
                tempCount++;
            } else {
                if (tempCount > finalCount) {
                    finalCount = tempCount;

                }
                tempCount = 0;
            }
        }

        if (tempCount > finalCount) {
            finalCount = tempCount;
        }
        return finalCount;
    }

    public static int maxConsecutive14(int nums[], int k) {
        int tempCount = 0;
        int finalCount = 0;

        for (int x : nums) {
            if (x == k) {
                tempCount++;
            } else {
                if (tempCount > finalCount) {
                    finalCount = tempCount;

                }
                tempCount = 0;
            }
        }

        if (tempCount > finalCount) {
            finalCount = tempCount;
        }
        return finalCount;
    }

    public static void reverse17(int arr[], int start, int end) {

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
    }

    public static void rotateArrayLeft(int arr[], int k) {
        int n = arr.length - 1;
        reverse(arr, 0, n);
        reverse(arr, 0, n - k);
        reverse(arr, n - k + 1, n);

        for (int x : arr) {
            System.out.print(x + " ");
        }

    }

    public static void reverse(int arr[], int start, int end) {

        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

    public static int[] maxAndSmax(int arr[]) {
        int max = Integer.MIN_VALUE;
        int Smax = Integer.MIN_VALUE;

        for (int x : arr) {
            if (x > max) {
                Smax = max;
                max = x;
            } else if (x > Smax && x != max) {
                Smax = x;
            }
        }
        // res[0] = max;
        // res[1] = Smax;
        return new int[] { max, Smax };
    }

    public static boolean isPalindrome(int n) {
        int originalNum = n;
        int sum = 0;
        while (n > 0) {
            int digit = n % 10;
            sum = sum * 10 + digit;
            n /= 10;
        }
        return originalNum == sum;

    }

    public static int getUniqueElements(int arr[]) {
        int min = arr[0];
        int max = arr[0];

        for (int x : arr) {
            if (x > max) {
                max = x;
            } else if (x < min) {
                min = x;
            }
        }

        int freq[] = new int[max - min + 1];

        for (int x : arr) {
            freq[x - min]++;
        }

        for (int i = 0; i < freq.length; i++) {
            if (freq[i] == 1) {
                return i + min;
            }
        }

        throw new NoSuchElementException();

    }

    public static void main(String[] args) {
        // int a[] = { 10, 20, 30, 40, 50 };
        // int b[] = { 2, 3, 4, 5, 6 };

        // String[] str = { "Mohan", "sohanh", "Rohan", "Alam" };

        // System.out.println("Display array before swaping : ");
        // displayArr(a);
        // displayArr(b);

        // int[] temp = a;
        // a = b;
        // b = temp;

        // System.out.println("Display array after swaping : ");

        // displayArr(a);
        // displayArr(b);

        // printLengthString(str);
        // printLargest(str);
        // System.out.println(" Print the count of even no. of string : ");
        // printAndCountEven(str);

        // originalToResultant6(a);

        // int arr[] = { 6, 1, 1, 1, 7, 7, 1, 1, 1, 1 };
        // System.out.println(maxConsecutive13(arr));

        // int k = 6;
        // System.out.println(maxConsecutive14(arr, k));

        // reverse17(arr, 0, arr.length / 2);

        // int arr1[] = { 1, 2, 3, 4, 5, 6, 7 };

        // System.out.println();

        // rotateArrayLeft(arr1, 2);
        // System.out.println();
        // System.out.println(maxAndSmax(arr1));

        // System.out.println(isPalindrome(121));

        // int range = 101;
        // int count = 0;
        // // int result[] = new int[range];

        // ArrayList<Integer> list = new ArrayList<>();

        // for(int i = 1; i<range; i++){
        // if(isPalindrome(i)){
        // // result[i] = i;
        // list.add(i);
        // count++;
        // }
        // }

        // System.out.println("Total count is : "+count);
        // // for(int i = 0; i<result.length; i++){
        // // System.out.print(result[i] +" ");
        // // }

        // int result[] = new int[list.size()];
        // System.out.println();

        // System.out.println(list);
        // for(int i = 0; i<list.size(); i++){
        // result[i] = list.get(i);
        // }

        // for(int x : result){
        // System.out.print(x +" ");
        // }

        int arr2[] = { 8, 7, 5, 8, 10, 5, 10, 7 };

        System.out.println(getUniqueElements(arr2));

    }
}
