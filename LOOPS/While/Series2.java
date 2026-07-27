// package While;

public class Series2 {

    public static double getSolution(int n){
        double  result = 0;

        // 1/1+1/2+1/3+......UPTO N
        for(int i = 1; i<=n; i++){
            result +=(1.0/i);
           
        }
        return result;
    }

    public static void main(String[] args) {
        int n = 4;
        System.out.println("Result is : " + getSolution(n));
    }
    
}
