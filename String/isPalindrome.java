import java.util.HashSet;

public class isPalindrome {

    public static boolean isPalindromeString(String str) {
        int start = 0;
        int end = str.length() - 1;
        str = str.toLowerCase();
        while (start <= end) {
            if (str.charAt(start) != str.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }

    public static boolean isPalindromeArr(int arr[]) {
        int start = 0;
        int end = arr.length - 1;
        while (start <= end) {
            if (arr[start] != arr[end]) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }

    public static void removeDuplicates(String str) {
        HashSet<Character> hs = new HashSet<>();

        for (int i = 0; i < str.length(); i++) {
                char ch = str.charAt(i);
                hs.add(ch);
        }

        System.out.println("after removing : "+String.valueOf(hs));
    }

    public static void countFreq(char[] ch){
        int[] freq = new int[256];

        for(char c : ch){
            freq[c]++;
        }

        for(int i = 0; i<256; i++){
            char x = (char)i;
            if(freq[i]>0)
            System.out.println(x + " ->  "+ freq[i]);
        }


    }

//     public static void countFreq(char[] ch) {
//     int[] freq = new int[256]; // ASCII size

//     // Count frequency of each character
//     for (char c : ch) {
//         freq[c]++;
//     }

//     // Print only characters that appear at least once
//     for (int i = 0; i < 256; i++) {
//         if (freq[i] > 0) {
//             System.out.println((char)i + " -> " + freq[i]);
//         }
//     }
// }

    public static void main(String[] args) {
        String str = "abbba";
        System.out.println(isPalindromeString(str));

        int arr[] = { 1, 2, 3, 3, 2, 1 };
        System.out.println(isPalindromeArr(arr));

        removeDuplicates(str);


        char ch[] =  {'a','b','c','c','b'};

        countFreq(ch);


        




    }
}
