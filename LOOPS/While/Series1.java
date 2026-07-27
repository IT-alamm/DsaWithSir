package While;

import java.util.Scanner;

public class Series1 {
      public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

    //  1^2*2+2^2*3+3^2*4+........upto n 
        System.out.print("Enter a number to find a series to be : ");
        int n = sc.nextInt();
        int a = 1;
        
       
        int result = 0;

        for(int i = 2; i<=n+1; i++){
             result += a*a*i;
             
             a = i;

        }
        System.out.println("result is : "+ result );
    }
}
