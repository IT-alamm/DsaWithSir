public class Permut {

    public static int getPermutation(int n, int r){
        if(r > n){
            System.out.println("Not possible...");
            return 0;
        }
        int perm = 1; 
        for(int i = 0; i < r; i++){
            perm = perm * (n-i);
        }
        return perm;
    }
    
    public static void main(String[] args) {

        int n = 6; 
        int r = 4;
        int result = getPermutation(n, r);
        System.out.println(result);
        
    }
}
