public class Merge {

    public static void printArr(int arr[]) {
        for (int x : arr) {
            System.out.print(x + " ");
        }
        System.out.println();
    }

    public static int[] mergeSortedArr(int arr1[], int arr2[]) {

        int n = arr1.length;
        int m = arr2.length;

        int arr3[] = new int[n + m];

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < n && j < m) {
            if (arr1[i] < arr2[j]) {
                arr3[k] = arr1[i];
                k++;
                i++;
            } else {
                arr3[k] = arr2[j];
                k++;
                j++;
            }
        }

        // remaining elements for i and j
        if (i < n) {
            arr3[k] = arr1[i];
            k++;
            i++;
        }

        if (j < m) {
            arr3[k] = arr2[j];
            k++;
            j++;
        }

        return arr3;
    }

    public static int kadanes(int arr[]) {
        int n = arr.length;

        int cs = 0;
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            cs += arr[i];

            max = Math.max(cs, max);

            if(cs < 0){
                cs = 0;
            }

        }
        return max;
    }

    public static void main(String[] args) {

        int arr1[] = { 1, 3, 5, 7, 9, 15 };
        int arr2[] = { 2, 4, 6, 8, 10, 11, 13, };

        int result[] = mergeSortedArr(arr1, arr2);
        printArr(result);


        int arr3[] = {-2, 1, -3, 4, -1, 2, 1, -5, 4};

        System.out.println(kadanes(arr3));

    }
}
