
import java.util.Scanner;

// package DsaWithSir.ControlFlowStatement;
  // if((n%400==0) && (n%100)%4==0 ) 
public class LeapYear {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENter a number : ");
        int n = sc.nextInt();
        // int n = 2004;
    if ( (n % 400 == 0) || (n % 4 == 0 && n % 100 != 0) ){
            System.out.println(n+" is a leap year");
        }else{
            System.out.println(n+" is not a leap year");
        }
    }
}
