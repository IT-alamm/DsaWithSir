package While;
import java.util.Scanner;



public class SumOfCube {
    
    public static void main(String[] args) {
        System.out.println("main methods");
        int i =1,  sum = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a no to find the sum of upto n cube : ");
        int n = sc.nextInt();
        while(i<=n){
            if(i%2!=0){ 
                sum  = sum + i*i*i;
            }
            
            i++;
        }
        System.out.println("sum is : "+sum);
        
    }
}
