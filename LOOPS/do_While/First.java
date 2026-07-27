// package do_While;

public class First {
    
    public static void main(String[] args) {
        //  do while Loop
        // int i = 1;
        // do { 
        //     System.out.println("i : "+i);
        //     i++;
            
        // } while (i<=10);

        // break : its a keyword by using break keyword we can break the execution of line
        // int i = 1; 
        // while(i<=10){
        //     if(i%8==0){
        //         break;
        //     }
        //     System.out.println(i);
        //     i++;
        // }

        // continue : continue is a keyword with the help of continue keyword we can skip the present iteration 
        int[] arr = {3,2,6,4,8,9,11,14,18,17};
        for(int i = 0; i<arr.length; i++){
            if(arr[i]%2==0)
            continue;
            System.out.println(" Elements of "+ i + " is : "+arr[i]);
        }
        
    }
}
