package While;

public class SumOfOddFraction {

    public static double sumOfFraction(int n){
        double sum = 0;
        int i = 1;
        while(i<=n){
            if(i%2!=0){
            sum = sum + (1.0/i);
            }
            i++;
        }
        return sum;
    }

    public static void main(String[] args) {
        int n = 5;
        System.out.println("Result is : "+ sumOfFraction(n));
        
    
    }
}
