

public class Count {

    public static int countChar(String str){
          int count = 0;
        for(int i=0; i<str.length(); i++){
            count++;
        }
        return count;

    }

    public static int countCharSpecic(String str){
        int count = 0 ;
      for(int i = 0; i<str.length(); i++){
        if(str.charAt(i)== 97){
            count++;           
        }
      }
        return count;
    }


     public static int countVowels(String str){
        int count = 0 ;
        str = str.toLowerCase();
      for(int i = 0; i<str.length(); i++){
        if(str.charAt(i)== 'a' ||  str.charAt(i)=='e' || str.charAt(i)=='i' || str.charAt(i)=='o' || str.charAt(i)=='u')
            count++;           
        
      }
        return count;
    }

    public static boolean isPalindrome(int arr[]){
        int n = arr.length;
        System.out.println(n);
        for(int i = 0; i<  (n-1)/2; i++){
            if(arr[i] !=arr[n-i-1]){
                return false;
            }
        }
        return true;

    }

     public static boolean isPalindromeString(String str){

        int n =  str.length();
        for(int i = 0; i<  (n-1)/2; i++){
           if(str.charAt(i)!=str.charAt(n-i-1))
                return false;   
        }
        return true;

    }

    
    public static void main(String[] args) {
        System.out.println("=========================Main method Satarats======================");
      
        String Str1= "mahtab Alam";
    //    System.out.println(countChar(Str1));

       String str2 ="  ;oadilvhaljkvnalv";
    //    System.out.println(countCharSpecic(str2));


    //    System.out.println(countVowels(str2));

    //    int arr[] = {1,3,4,3,1};
    // //    int[] arr = {1, 2, 3, 4};
    //    System.out.println(isPalindrome(arr));

    String str3 = "markram";
    System.out.println(isPalindromeString(str3));

    }
}
