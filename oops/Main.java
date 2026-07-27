
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

@FunctionalInterface
interface Calculator {
    int sum(int a, int b);
}

public class Main {

    public static int getFibb(int n) {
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

    public static int findDuplicate(int[] n) {

        Set<Integer> hs = new HashSet<>();

        for (int x : n) {
            if (hs.contains(x))
                return x;
            hs.add(x);
        }
        return -1;
    }

    public static void kadanesAlgo(int[] arr) {
        int maxSum = arr[0];
        int currSum = 0;

        int start = 0, end = 0, tempStart = 0;

        for (int i = 0; i < arr.length; i++) {
            currSum += arr[i];

            if (currSum > maxSum) {
                maxSum = currSum;
                start = tempStart;
                end = i;
            }

            if (currSum < 0) {
                currSum = 0;
                tempStart = i + 1;
            }
        }

        // Print output in required format
        System.out.print("Maximum Sum : " + maxSum + ", Subarray : [");

        for (int i = start; i <= end; i++) {
            System.out.print(arr[i]);
            if (i < end) {
                System.out.print(",");
            }
        }
    }

    public static double calculateSpeed(double distance, double time) {

        if (time < 1 || time > 60) {
            System.err.println("Error");
            // return 0;
            return 0;
        }
        double speed = (distance / time) * 18 / 5;
        return speed;
    }

    public static double calSpeed() {
        Scanner sc = new Scanner(System.in);
        double speed;
        System.out.println("Enter distance : ");
        double distance = sc.nextDouble();
        System.out.println("Enter time : ");
        double time = sc.nextDouble();

        if (time < 1 || time > 60) {
            System.err.println("Error");
            return -1;
        } else {
            speed = (distance / time) * 18 / 5;
        }
        return speed;
    }

    public static void printSubarray(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                System.out.print("(");
                for (int k = i; k <= j; k++) {
                    System.out.print(arr[k]);
                    if (k < j) {
                        System.out.print(",");
                    }
                }
                System.out.println(")");
            }
        }
    }

    public static void printSubsequence(int[] arr) {
        int n = arr.length;
        int total = 1 << n; // 2^n

        for (int i = 0; i < total; i++) {
            for (int j = 0; j < n; j++) {

                if ((i & (1 << j)) != 0) {
                    System.out.print(arr[j] + " ");
                }
            }
            System.out.println();
        }
    }

    public static List<List<Integer>> getSubsequences(int[] arr) {
        int n = arr.length;
        int total = 1 << n;

        List<List<Integer>> result = new ArrayList<>();

        for (int i = 0; i < total; i++) {
            List<Integer> temp = new ArrayList<>();

            for (int j = 0; j < n; j++) {
                if ((i & (1 << j)) != 0) {
                    temp.add(arr[j]);
                }
            }

            result.add(temp);
        }

        return result;
    }

    public static int windowSum(int[] arr, int k) {
        int windowSum = 0;
        int maxSum = Integer.MAX_VALUE;

        for (int i = 0; i < k; i++) {
            windowSum += arr[i];
        }

        maxSum = windowSum;

        // Side window
        for (int i = k; i < arr.length; i++) {
            windowSum += arr[i];
            windowSum -= arr[i - k];

            maxSum = Math.max(windowSum, maxSum);
        }
        return maxSum;
    }

    public static int maxAverage(int[] arr, int k) {
        int windowSum = 0;
        int maxSum = Integer.MAX_VALUE;

        for (int i = 0; i < k; i++) {
            windowSum += arr[i];
        }

        maxSum = windowSum;

        // Side window
        for (int i = k; i < arr.length; i++) {
            windowSum += arr[i];
            windowSum -= arr[i - k];

            maxSum = Math.max(windowSum, maxSum);
        }
        return maxSum / k;
    }

    public static void maxAverage1(int[] arr, int k) {
        int windowSum = 0;
        int maxSum = Integer.MAX_VALUE;

        for (int i = 0; i < k; i++) {
            windowSum += arr[i];
        }

        maxSum = windowSum;

        // Side window
        for (int i = k; i < arr.length; i++) {
            windowSum += arr[i];
            windowSum -= arr[i - k];

            maxSum = Math.max(windowSum, maxSum);
            System.out.println("Average : " + (double) (maxSum / k));
        }

    }

    public static int longestSubarray(int[] arr, int k) {
        int left = 0;
        int sum = 0;
        int maxLen = 0;

        for (int right = 0; right < arr.length; right++) {
            sum += arr[right];

            while (sum >= k) {
                sum -= arr[left];
                left++;
            }
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }

    public static void printSubArrayAndSum(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            int sum = 0;

            for (int j = i; j < n; j++) {
                sum += arr[j];

                System.out.print("[");

                for (int k = i; k <= j; k++) {
                    System.out.print(arr[k]);
                    if (k < j)
                        System.out.print(",");
                }
                System.out.println("] -> " + sum);
            }
        }
    }

    public static void printSubsequence1(int[] arr, int index, String result) {
        if (index == arr.length) {
            System.out.println(result.trim());
            return;
        }

        // include
        printSubsequence1(arr, index + 1, result + arr[index] + " ");

        // exclude
        printSubsequence1(arr, index + 1, result);
    }

    public static void printSubsequence2(int[] arr) {
        int n = arr.length;
        int total = 1 << n;

        for (int i = 0; i < total; i++) {
            System.out.print("(");

            for (int j = 0; j < n; j++) {
                if ((i & (1 << j)) != 0) {
                    System.out.print(arr[j]);
                }
            }

            System.out.println(")");
        }
    }

    public static List<List<Integer>> printSubsequence3(int[] arr) {
        int n = arr.length;
        int total = 1 << n;

        List<List<Integer>> result = new ArrayList<>();

        for (int i = 0; i < total; i++) {
            List<Integer> l1 = new ArrayList<>();
            for (int j = 0; j < n; j++) {
                if ((i & (1 << j)) != 0) {
                    l1.add(arr[j]);
                }
            }
            result.add(l1);
        }
        return result;
    }

    public static boolean isHapppy(int n) {
        if (n == 1 || n == 7) {
            return true;
        }

        while (n > 9) {
            int sum = 0;
            while (n > 0) {
                int digit = n % 10;
                sum += digit * digit;
                n /= 10;
            }
            n = sum;
        }
        return n == 1 || n == 7;
    }

    // pubic List<Interger> inOrder(int[])

    public static int maxArea(int[] arr) {
        int start = 0;
        int end = arr.length - 1;
        int maxWater = 0;

        while (start < end) {
            int w = end - start;
            int h ;

            if(arr[start]<arr[end]){
               h  = arr[start++];
            }else{
                h = arr[end--];
            }

            int area = h * w;
           if(area>maxWater){
            maxWater = area;
           }
        }
        return maxWater;
    }

    public static void main(String[] args) {
        Calculator cal = (a, b) -> a + b;
        // System.out.println(cal.sum(4, 8));

        System.out.println(getFibb(4));
        int[] arr = { 1, 3, 5, 7, 8, 6, 7 };
        System.out.println(findDuplicate(arr));

        int[] arr3 = { 1, 2, 3 };

        printSubarray(arr3);

        int result = (1 << 3) - 1;
        System.out.println(result);

        // printSubsequence(arr3);

        System.out.println(getSubsequences(arr3));
        ;

        int[] arr4 = { 2, 1, 5, 1, 3, 2 };

        System.out.println(windowSum(arr4, 3));
        System.out.println(maxAverage(arr4, 3));

        maxAverage1(arr4, 3);

        int[] arr5 = { 1, 2, 1, 0, 1, 1, 0 };

        System.out.println(longestSubarray(arr5, 4));

        printSubArrayAndSum(arr4);

        int[] arr6 = { 1, 2, 3 };

        printSubsequence1(arr6, 0, "");

        printSubsequence2(arr6);

        List<List<Integer>> l1 = printSubsequence3(arr6);

        System.out.println(l1);

        int[] arr7 = {1,8,6,2,5,4,8,3,7};

        System.out.println("Max area : " + maxArea(arr7));

    }
}