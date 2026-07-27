import java.util.Scanner;

public class Fibbonacci {

    public static int fibbonacci(int n){
        if(n<=1){
            return n;
        }
        return fibbonacci(n-1)+fibbonacci(n-2);
    }


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a no . to find fibbonacci number : ");
        int n = sc.nextInt();
        System.out.println(fibbonacci(n));
    }
}
