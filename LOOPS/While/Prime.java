public class Prime {
    public static void main(String[] args) {
        int n = 100;
        
    //    for(int num = 2; num<=n; num++){
    //         int count = 0;

    //     for(int i = 1; i<=num; i++){
    //         if(num%i==0){
    //             count++;
    //         }
    //     }
    //     if(count == 2){
    //         System.out.print(num +" ");
    //     }

    //    }

    int num = 2;
    while(num<=n){
        int count = 0;
        int i = 1;
        while(i<=num){
            if(num%i==0){
                count++;
            }
            i++;
        } 
        if(count==2){
            System.out.print(num +" ");
        }
        num++;
    }  
    }
}
