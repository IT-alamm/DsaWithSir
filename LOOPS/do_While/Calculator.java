
import java.util.Scanner;


public class Calculator {

    private  String name; 
    // Constructors
    public Calculator(String name){
        this.name=name;
    }

    // Getters
     public String getName() {
        return name;
    }
    // Setters
      public void setName(String name) {
        this.name = name;
    }
    

    // Function of Calculator 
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
      public static int fibbonacci(int n){
        if(n<=1){
            return n;
        }
        return fibbonacci(n-1)+fibbonacci(n-2);
    }

     public static long powerOfTwoNum(int a , int b){
        long result = 1;
        for(int i = 1; i<=b; i++){
            result *=a;
            
        }
        return result;
        
    }

    public static String printBinary(int n) {
        String bin = " ";
        while (n > 0) {
            int next = n % 2;
            bin = next+bin;
            n /= 2;
        }
       return bin;

    }

    public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Customer Name: ");
            String name = sc.nextLine();
            Calculator obj = new Calculator(name);

          
            int choice,n;
            do { 

                System.out.println(" 1 : Factorial ");
                System.out.println(" 2 : Prime ");
                System.out.println(" 3 : Fibbonaci ");
                System.out.println(" 4 : Power ");
                System.out.println(" 5 : Binary ");
                System.out.println(" 6 : Exit ");
                System.out.println("Enter your choice :");
                choice = sc.nextInt();
                
                switch (choice) {
                    case 1:    

                        System.out.println("Enter a number to find factorial of number : ");
                         n = sc.nextInt();
                        int result = getFactorial(n);
                         System.out.println("Factorial of "+n+ " is : "+result);
                            break;


                    case 2:  

                         System.out.println("Enter a number to check a number is prime or not : ");
                         n = sc.nextInt();
                         if(isPrime(n)){
                          System.out.println(n +" is a prime number");
                         }else{
                         System.out.println(n +" is not a prime number");
                         }  
                           break;


                    case 3: 
                     
                      System.out.println("Enter a no . to find fibbonacci number : ");
                      n = sc.nextInt();
                      int fibb = fibbonacci(n);
                      System.out.println("Fibbonaci of "+n + " is : "+fibb);
                      break;


                    case 4:

                        System.out.println("Enter a base number : ");
                        int a = sc.nextInt();
                        System.out.println("Enter a exponets number  : ");
                        int b = sc.nextInt();
                        long power = powerOfTwoNum(a, b);
                        System.out.println("Power of "+a+ " is to "+b +" is "+power);
                          break;


                    case 5:

                         System.out.println("Enter a number : ");
                         a = sc.nextInt();
                         String bin = printBinary(a);
                         System.out.println("Binary number of "+ a + " is : " +bin);
                          break;


                    case 6:

                        System.out.println("Thank for using my handmade calculator "); 
                          break;


                    default:
                       System.out.println("Invalid Input! try again ");   
                }   
            } while (choice !=6);
            sc.close();
    }
}
