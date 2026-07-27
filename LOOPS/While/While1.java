
public class While1 {
    public static void main(String[] args) {
        // first way
        // int n = 100;
        // int i = 1; 
        // int count = 0;
        // while(i<=n){
        //     if(n%i==0){
        //         System.out.println(i);
        //         count++;
        //     }
        //     i++;
        // }
        // System.out.println("Total count is "+count);


        // 2nd Way 

        // int n= 32;
        // int i = 1;

        // while(i<=n/2){
        //     if(n%i==0){
        //         System.out.println(i);
        //     }
        //     i++;
        // }  
        // System.out.println(n);

        // 3rd way  to find factor of a number 

        // int n =100;
        // int i  = 1; 
        // while(i<=Math.sqrt(n)){
        //     if(n%i==0){
        //         int fact1 = i;
        //         int fact2 = n/i;
        //         if(fact1 == fact2){
        //         System.out.println(fact1);
        //         }else{
        //             System.out.println(fact1);
        //             System.out.println(fact2);
        //         }
        //     }
        //     i++;
            

        // }

        // find the prime number between threm 

        int n= 100;
        int i = 2;
        while(i<=n){
            if(i%i==0 && i/i==0){
                System.out.println(i);
            }
            i++;
        }
    } 
}
