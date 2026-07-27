package While;

import java.util.Scanner;

public class PowerOfTwoNum {
    public static long powerOfTwoNum(int a , int b){
        long result = 1;
        for(int i = 1; i<=b; i++){
            result *=a;
            
        }
        return result;
        
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a base number : ");
        int a = sc.nextInt();
        System.out.println("Enter a exponets number  : ");
        int b = sc.nextInt();

        System.out.println(powerOfTwoNum(a,b));

    }
    
}
