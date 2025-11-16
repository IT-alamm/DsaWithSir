import java.util.Scanner;

public class CreationOfNewArray {

    public static void swap(int arr[], int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void printArr(int arr[]) {
        for (int x : arr) {
            System.out.print(x + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int j = 2;
        int k = 4;
        System.out.println("Enter the size of the arrays : ");
        int size = sc.nextInt();
        int[] arr = new int[size];
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Enter the " + (i + 1) + "th eleement : ");
            arr[i] = sc.nextInt();
        }

        System.out.print("elemenets before swapping : ");
        printArr(arr);

        swap(arr, j, k);

        System.out.print("elemenets after swapping : ");

        printArr(arr);
    }
}
