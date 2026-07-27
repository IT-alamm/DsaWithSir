
// package While.whileIII;

import java.util.Scanner;

public class While {
    public static void printRightToLeft(int n) {
        while (n > 0) {
            int rem = n % 10;
            System.out.println(rem);
            n = n / 10;
        }
    }

    public static void printEven(int n) {
        while (n > 0) {
            int rem = n % 10;
            if (rem % 2 == 0) {
                System.out.println(rem);
            }
            n = n / 10;
        }
    }

    public static void printOdd(int n) {
        while (n > 0) {
            int rem = n % 10;
            if (rem % 2 != 0) {
                System.out.println(rem);
            }
            n = n / 10;
        }
    }

    public static void printGreaterThan5(int n) {
        while (n > 0) {
            int rem = n % 10;
            if (rem >= 5) {
                System.out.println(rem);
            }
            n = n / 10;
        }
    }

    public static void printBiggest(int n) {
        int bigest = 0;
        int rem;
        while (n > 0) {
            rem = n % 10;
            if (rem > bigest) {
                bigest = rem;

            }
            n = n / 10;
        }
        System.out.println("Biggest is : " + bigest);

    }

    public static void printDifferenceOfBiggestSmallest(int n) {
        int biggest = 0;
        int smallest = 9;

        while (n > 0) {
            int rem = n % 10;
            if (rem > biggest) {
                biggest = rem;

            }
            if (rem < smallest) {
                smallest = rem;
            }

            n = n / 10;
        }
        int differnce = biggest - smallest;
        System.out.println("Differnce is : " + differnce);

    }

    public static void printCount(int n) {
        int count = 0;
        while (n > 0) {
            int rem = n % 10;
            count++;
            n = n / 10;
        }
        System.out.println("Count is : " + count);
    }

    public static void printCountZeros(int n) {
        int count = 0;
        while (n > 0) {
            int digit = n % 10;
            if (digit == 0)
                count++;
            n = n / 10;
        }
        System.out.println("Count is : " + count);
    }

    public static void print3Appeared(int n) {
        int count = 0;
        while (n > 0) {
            int digit = n % 10;
            if (digit == 3) {
                count++;
            }

            n = n / 10;
        }
        System.out.println("Count of 3 is : " + count);
    }

    public static void printSumOfDigit(int n) {
        int sum = 0;
        while (n > 0) {
            int digit = n % 10;
            sum += digit;
            n = n / 10;
        }
        System.out.println("Sum of each digit is " + sum);

    }

    public static void printSumOfOddDigit(int n) {
        int sum = 0;
        while (n > 0) {
            int digit = n % 10;
            if (digit % 2 != 0) {
                sum += digit;
            }

            n = n / 10;
        }
        System.out.println("Sum of each digit is " + sum);

    }

    public static void printSumOfLessThanEqual5(int n) {
        int sum = 0;
        while (n > 0) {
            int digit = n % 10;
            if (digit <= 5) {
                sum += digit;
            }

            n = n / 10;
        }
        System.out.println("Sum of each digit is " + sum);

    }

    public static boolean isIncreasing(int n) {
        int prev = 10;
        int current;
        while (n > 0) {
            current = n % 10;

            if (current >= prev) {
                return false;
            }

            prev = current;
            n = n / 10;
        }

        return true;
    }

    public static boolean isDecreasing(int n) {
        int prev = 0;
        int current;
        while (n > 0) {
            current = n % 10;

            if (current <= prev) {

                return false;
            }

            prev = current;
            n = n / 10;
        }

        return true;
    }

    public static void printFactorialOfEach(int n) {
        int fact;
        while (n > 0) {
            int digit = n % 10;
            fact = 1;
            for (int i = 1; i <= digit; i++) {
                fact *= i;

            }
            System.out.println("factorail of " + digit + " is " + fact);
            n = n / 10;
        }
    }

    public static void printSumOfFactorialOfEach(int n) {
        int fact, sum = 0;
        while (n > 0) {
            int digit = n % 10;
            fact = 1;
            for (int i = 1; i <= digit; i++) {
                fact *= i;

            }
            sum += fact;
            System.out.println("factorail of " + digit + " is " + fact);

            n = n / 10;

        }
        System.out.println("Sum of factoraial of each number is : " + sum);
    }

    public static boolean isStrongNumber(int n) {
        int fact, sum = 0;
        int num = n;
        if (n < 0) {
            return false;
        }
        while (n > 0) {
            int digit = n % 10;
            fact = 1;
            for (int i = 1; i <= digit; i++) {
                fact *= i;

            }
            sum += fact;
            n = n / 10;
        }
        if (sum == num) {
            return true;
        } else {
            return false;
        }

    }

    public static void printReverseNum(int n) {

        while (n > 0) {
            int digit = n % 10;
            System.out.print(digit);
            n = n / 10;
        }

    }

    public static boolean isPalindrome(int n) {
        int digit;
        int rev = 0;
        int num = n;
        while (n > 0) {
            digit = n % 10;
            rev = rev * 10 + digit;
            n = n / 10;
        }
        if (rev == num) {
            return true;
        } else {
            return false;
        }

    }

    public static void checkPalindrome(String str) {
        String reverse = " ";
        int x = str.length() - 1;
        String s1 = str;
        while (x >= 0) {
            reverse += str.charAt(x);
            x--;
        }
        if (s1.equals(reverse)) {
            System.out.println(str + " is a palindrome ");
        } else {
            System.out.println(str + " is not a  palindrome ");
        }

    }

    public static void printBinary(int n) {
        String bin = " ";
        while (n > 0) {
            int next = n % 2;
            bin = next+bin;
            n /= 2;
        }
        System.out.println("Bianary number is : "+bin);

    }

    public static boolean  iaIncreasingDigit(int n){
        int prev = n%10;
        n /=10;
        while(n>0){
            int next = n%10;
            if(next>prev){
                return false;
            }

            n = n/10;
        }
        return true;
    }

     public static boolean  iaDecreasingDigit(int n){
        int prev = n%10;
        n /=10;
        while(n>0){
            int next = n%10;
            if(next<prev){
                return false;
            }

            n = n/10;
        }
        return true;
    }

    public static String ocatalDigit(int n) {
        String oct = " ";
        while (n > 0) {
            int next = n % 8;
            oct = next+oct;
            n /= 8;
        }
        return oct;

    }


    public static long getFactorial(int n){
        long fact = 1; 
        int i =1;
        while(i<=n){
            fact *= i;
            i++;
        }
        return fact;
    } 

    public static void factorialOfEachDigit(int n){
       
        while(n>0){
            int digit = n%10;
           System.out.println( digit +"!="+getFactorial(digit));
           n /=10;
        }
    }
 
     
  public static int getCountOfDigit(int n){
        int count = 0;
        while(n>0){
            count++;
            n /=10;
        }
        return count;
    }
    public static int getPower(int a, int b){
        int power =1;
        int i =1;
        while(i<=b){
            power *= a;
            i++;
        }
        return power;
    }

    public static void printLeftTooRight(int n){
        int count = getCountOfDigit(n);
        while(count>0){
            int rem = (n/getPower(10, count-1))%10;
            System.out.print(rem +" ");  
            count--;
          
        }
    }

    public static int secondMax(int arr[]){
      int   max = 0;
    int  SMax = 0;
       for(int i = 0; i<arr.length; i++){
        if(arr[i]>max){
            SMax = max;
            max = arr[i];
        }else{
            SMax = Math.max(SMax, arr[i]);
        }
       }
       return SMax;
    }

    public static void PrintPattern(int n){
        int a = n;
        for(int i = 1; i<=a; i++,n--){
            for(int j = 1; j<=a; j++){
                System.out.print(n +" ");
            }
            
            System.out.println();
    }
}

public static boolean IsPalindrome(int n){
    String str = n+"";
    int start = 0;
    int end = str.length()-1;
    while(start<end){
        if(str.charAt(start)!=str.charAt(end)){
            return false;
        }
        start++;
        end--;
    }
    return true;

}

public static String PrintReverseOne(String str){
    
    String rev = "";
    int i = str.length()-1;
    while(i>=0){
         rev =rev + str.charAt(i);
        i--;
    }
    return rev;
}

    public static void main(String[] args) {
        System.out.println("==================================Main method starts========================");
        // Scanner sc = new Scanner(System.in);
        // System.out.println("Ente a number : ");
        // int n = sc.nextInt();

        // int n = 43705;
        // int n = 12345;
        // int n = 54321;
        // int n = 42065;
        // int n = 145;
        // int n = 12233221;
        // String str = "abba";
        // String str = "afkhfla";

        // printRightToLeft(n); //Q1
        // printEven(n); // Q2
        // printOdd(n); // Q3
        // printGreaterThan5(n); //Q4
        // printBiggest(n); //Q5
        // printDifferenceOfBiggestSmallest(n); //Q6
        // printCount(n); //Q7
        // printCountZeros(n); //Q10

        // print3Appeared(n); //Q11
        // printSumOfDigit(n); //Q15
        // printSumOfOddDigit(n); //Q17

        // printSumOfLessThanEqual5(n); //Q18
        // boolean result = isIncreasing(n); //Q21
        // System.out.println(result);

        // boolean result = isDecreasing(n); //Q22
        // System.out.println(result);
        // printFactorialOfEach(n); //Q26

        // printSumOfFactorialOfEach(n); //Q27

        // Q28
        // System.out.println(isStrongNumber(n));
        // printReverseNum(n); // Q29

        // System.out.println(isPalindrome(n)); // Q30

        // checkPalindrome(str); //Q32(
    

        // printBinary(n);  // Q35

        // System.out.println("IsIncreasing : "+iaIncreasingDigit(n));

        // System.out.println(ocatalDigit( n));  //

        // System.out.println(iaDecreasingDigit(n));

        // factorialOfEachDigit(n);
        //  System.out.println(getCountOfDigit(n));
        // System.out.println(getPower(10,3));
        // printLeftTooRight(n);

        // int arr[] = {4,3,7,0,9,18,11};
        // System.out.println(secondMax(arr));
        // PrintPattern(5);
        // System.out.println(IsPalindrome(n));

    //    String str = "alaam";
    //    System.out.println(PrintReverseOne(str));

    
       

    }

}
