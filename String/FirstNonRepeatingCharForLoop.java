
import java.util.Scanner;

public class FirstNonRepeatingCharForLoop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        char result = firstNonRepeating(str);

        if (result == ' ') {
            System.out.println("No non-repeating character found.");
        } else {
            System.out.println("First non-repeating character is: " + result);
        }

        char result1 = firstNon(str);

        System.out.println(result1);

        sc.close();

        removeDuplicates(str);
    }

    public static char firstNon(String str) {
        int freq[] = new int[256];

        for (int i = 0; i < str.length(); i++) {
            freq[str.charAt(i)]++;
        }

        for (int i = 0; i < str.length(); i++) {
            if (freq[str.charAt(i)] == 1) {
                return str.charAt(i);
            }
        }
        return ' ';
    }

    public static char firstNonRepeating(String str) {

        int[] freq = new int[256]; // ASCII characters

        // 1st pass → count frequency
        for (int i = 0; i < str.length(); i++) {
            freq[str.charAt(i)]++;
        }

        // 2nd pass → find first character with frequency 1
        for (int i = 0; i < str.length(); i++) {
            if (freq[str.charAt(i)] == 1) {
                return str.charAt(i);
            }
        }

        return ' '; // if not found
    }



    public static void removeDuplicates(String str) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
                if(sb.indexOf(String.valueOf(ch))== -1){
                    sb.append(ch);

                }
        }
        System.out.println(sb);

    }
}
