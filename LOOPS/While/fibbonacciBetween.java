import java.util.Scanner;

public class fibbonacciBetween {

    public static void  fibbonacci(int n){

        int n1 = 0, n2 = 1, n3;
        System.out.print(n1 + " " + n2 + " ");

        for(int i = 1; i<n; i++){
            n3 = n1+n2;
            System.out.print(n3 + " ");
            n1 = n2;
            n2 = n3;

        }

    }
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        System.out.println("Enter a no . to find fibbonacci number : ");
        int n = sc.nextInt();

        fibbonacci(n);
    }
}
