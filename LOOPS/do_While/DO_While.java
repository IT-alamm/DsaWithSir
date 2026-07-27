// package do_While;

import java.util.Scanner;

public class DO_While {

      public static int getFactorial(int n){
        int fact = 1, i = 1;
        while(i<=n){
            fact = fact*i;
            i++;
        }
        return fact;
    }

    public static boolean isPrime(int n){
        if(n<2){
            return false;
        }else if(n==2 || n==30){
            return true;
        }else if(n%2==0){
            return false;
        }else{
            int i = 3;
            while(i*i<=n){
                if(n%i==0){
                    return false;
                }
                i +=2;
            }
        }
        return true;
    }

    public static void main(String[] args) {
         // Factorail of a number 

        // Scanner sc = new Scanner(System.in);
        // char c;
        // do{
        //       System.out.println("Enter a number to find factorial of number : ");
        //       int n = sc.nextInt();
        //       int result = getFactorial(n);
        //       System.out.println("Factorial of "+n+ " is : "+result);
        //       System.out.println("Enter Y/y to Continue....");
        //       c = sc.next().charAt(0);


        // }while(c=='Y' || c=='y');  

        // Prime or not 
              Scanner sc = new Scanner(System.in);
              char c;
                  do{
                      System.out.println("Enter a number to check a number is prime or not : ");
                      int n = sc.nextInt();
                      if(isPrime(n)){
                      System.out.println(n +" is a prime number");
                      }else{
                      System.out.println(n +" is not a prime number");
                      }
                      System.out.println("Enter Y/y to Continue....");
                      c = sc.next().charAt(0);
 
                    }while(c=='Y' || c=='y'); 
        
    }
}
