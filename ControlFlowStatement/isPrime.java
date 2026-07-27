
import java.util.Scanner;

public class isPrime {
    
    public static int isPrimeOrNot(int n){

          int count  = 0;
          int i = 1; 
       

        while(i*i<=n){
            if(n%i==0){
                int fact1 = i;
                int fact2 = n/i;
                if(fact1 == fact2){
                    System.out.println(fact1 + " ");
                    count++;
                }else{
                    System.out.println(fact1 + " " + fact2 + " ");
                    count+=2;
                }
            }
            i++;
        }
        return count;

    }


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to find a prime or not : ");
        int n = sc.nextInt();
        int count = isPrimeOrNot(n);
        System.out.println(count );
        if(count==2){
            System.out.println(n+" is a prime number");
        }else{
            System.out.println(n+" is not a prime number ");
        }

        
        // System.out.println(1 + " " + n + " ");
        // int count  = 0;
        // int i = 1; 
       

        // while(i*i<=n){
        //     if(n%i==0){
        //         int fact1 = i;
        //         int fact2 = n/i;
        //         if(fact1 == fact2){
        //             System.out.println(fact1 + " ");
        //             count++;
        //         }else{
        //             System.out.println(fact1 + " " + fact2 + " ");
        //             count+=2;
        //         }
        //     }
        //     i++;
        // }

        // if(count==2){
        //     System.out.println(n +" is a prime number ");
        // }else{
        //     System.out.println(n + " is not a prime number ");
        // }
    }
}
