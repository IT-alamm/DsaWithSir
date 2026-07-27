
import java.util.Arrays;

public class ReturLastChar {

    public static char returnLastChar(String str) {
        int n = str.length() - 1;
        char result = str.charAt(n);
        return result;
    }

    public static char upperToLower(char c) {
        if (c >= 'A' && c <= 'Z')
            return (char) (c + 32);

        else
            return c;

    }

    public static String countOfZerosAndOnes(String str) {
        int Zeros = 0;
        int Ones = 0;

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == '1') {
                Ones++;
            } else if (str.charAt(i) == '0') {
                Zeros++;
            }
        }

        return "Zeros : " + Zeros + ", Ones : " + Ones;

    }

    public static int[] countOfZerosAndOnesArray(String str) {
        int Zeros = 0;
        int Ones = 0;

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == '1') {
                Ones++;
            } else if (str.charAt(i) == '0') {
                Zeros++;
            }
        }

        return new int[] { Zeros, Ones };

    }

    public static int[] countOfZerosAndOnesArray1(String str) {
        int Zeros = 0;
        int Ones = 0;

        int arr[] = new int[5];

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == '1') {
                Ones++;
            } else if (str.charAt(i) == '0') {
                Zeros++;
            }
        }

        arr[0] = Zeros;
        arr[1] = Ones;

        return arr;

    }

    public static String reverseString(String str) {
        String rev = "";
        for (int i = str.length()-1; i >= 0; i--) {
            rev += str.charAt(i);
        }
        return rev;
    }


    public static String toggleCase(String str){
     StringBuilder sb =new StringBuilder();
     
     for(int i = 0; i<str.length(); i++){
        char ch = str.charAt(i);
        if(ch >='A' && ch <='Z') {
            sb.append((char)(ch + 32));
        }else if(ch >='a' && ch <='z'){
            sb.append((char) (ch-32));
        }
     }
     return sb.toString();
    }


    public static int[] findMinAndMax(int arr[]){
        int min = arr[0] , max = arr[0];
        for(int n : arr){
            if(n>max) max = n;
            if(n<min) min = n;
        }

        return new int[]{min, max};
    }

    public static int[] countVowelsAndConstants(String str){
        int vowels = 0;
        int constants = 0;
        str = str.toLowerCase();
        for(int i = 0; i<str.length(); i++){
            char ch = str.charAt(i);
            if("aeiou".indexOf(ch) != -1) vowels++;
            else if(ch >='a' && ch <= 'z') constants++;

        }
        return new int[]{vowels, constants};
    }

  

    

    public static void main(String[] args) {
        // System.out.println(returnLastChar("alaghj2jgd@"));

        // System.out.println(upperToLower('@'));
        String ele = "1000111";
        String ele1 = "Mahtab";
        String ele2 = "Java is a programig lang";
        System.out.println(countOfZerosAndOnes(ele));

        int result[] = countOfZerosAndOnesArray(ele);
        System.out.println("Zeros : " + result[0] + ", Ones : " + result[1]);

        int result1[] = countOfZerosAndOnesArray1(ele);
        System.out.println("Zeros : " + result1[0] + ", Ones : " + result1[1]);
        System.out.println(Arrays.toString(result));
        System.out.println(Arrays.toString(result1));

        System.out.println(reverseString("Java")); // Output: avaJ

        System.out.println(toggleCase("alAm"));

        // int arr[] = {5,3,6,2,8,9,1};
        int arr[] = {5,4,2,1,3};
        int resut2[] =  findMinAndMax(arr);
        System.out.println(Arrays.toString(resut2));


        int result4[] = countVowelsAndConstants(ele1);
        System.out.println(Arrays.toString(result4));

        System.out.println(Arrays.toString(countVowelsAndConstants(ele1)));

        
    }
}
