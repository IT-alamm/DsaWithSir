
import java.util.Scanner;

public class DecimalToHex {

    public static String ConvertDecToHex(int n){
        String hex = "";

            while(n>0){
                int rem = n%16;

                if(rem<10){
                    hex = rem + hex;
                }else{
                 hex = (char)(rem+55) + hex;
               }

                n /= 16;
            }
        return hex;
    }

    public static String ConvertHexToDeci(String s){
        int dec = 0;
        int sixteenMul = 1;

        for(int i = s.length()-1; i>=0; i--){
            char Z = s.charAt(i);

            if(Z>='0' && Z<='9'){
                dec = dec + sixteenMul*(Z-48);
            }else if(Z>='A' && Z<='F'){
                dec = dec + sixteenMul*(Z-55);
            }else if(Z >='a' && Z <='f')
                dec = dec + sixteenMul*(Z-87);
            else{
                return "Invalid no.";
            }

            sixteenMul *=16;
        }
            return String.valueOf(dec);
    }

    public static String ConvertDeciToBinaray(int n){
        String bin ="";

        while(n>0){
            int rem = n%2;
            bin = rem +bin;
            n /=2;
        }

        return bin;
    }



     public static String ConvertDeciToOctal(int n){
        String oct ="";

        while(n>0){
            int rem = n%8;
            oct = rem +oct;
            n /=8;
        }

        return oct;
    }

    public static void main(String[] args) {
        System.out.println("Main method");
        Scanner sc = new Scanner(System.in);

        // For a numbear input
        // System.out.println("Enter a number u want to converat a hexa-decimal : ");
        // int a = sc.nextInt();


         // For a numbear input
        System.out.println("Enter a string u want to converat a hexa-decimal : ");
        String s = sc.nextLine();



        // Converting a decimal to hexa-decimal 
        // String result = ConvertDecToHex(a);
        // System.out.println(a +" of hexa-decimal is " + result);



        //   // Converting a decimal to binary 
        // String result1 = ConvertDeciToBinaray(a);
        // System.out.println(a +" of binary  is " + result1);



        //    // Converting a decimal to Octal 
        // String result2 = ConvertDeciToOctal(a);
        // System.out.println(a +" of octal   is " + result2);



        String decimal = ConvertHexToDeci(s);
        System.out.println(s +" of decimal    is " + decimal);



    }
}



