public class PrimeOrNot {
    public static void main(String[] args) {
        // System.out.println("ENter a number to wanr a prime number : ");
        int count = 0;
        int n =17;
        int i = 1;
        while(i<=n){
            if(n%i==0){
                count++;
            }
            i++;
        }
        if(count == 2){
            System.out.println(n +" is a prime number  ");
        }else{
            System.out.println(n + " not a prime");
        }
        
    }
    
}
