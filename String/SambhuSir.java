import java.util.HashMap;
import java.util.Map;

public class SambhuSir {

    public static void printPattern(String str) {    //  aaabbbbccccddd   // a3b4c4d3
        StringBuilder sb = new StringBuilder();
        int count = 1;

        for (int i = 0; i < str.length(); i++) {

            if (i < str.length() - 1 && str.charAt(i) == str.charAt(i + 1)) {
                count++;
            } else {
                sb.append(str.charAt(i)).append(count);   
                count = 1;
            }
        }
        System.out.println(sb);
    }

    public static String getReverse(String s) {
        String rev = "";
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            rev = c + rev;
        }
        return rev;

    }

    public static String reverseWord(String s) {
        String rev = "";
        String temp = "";

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (c != ' ') {
                temp = temp + c;
            } else {
                rev = temp + " " + rev;
                temp = "";
            }

            if (i == s.length() - 1) {
                rev = temp + " " + rev;
            }
        }
        return rev.trim();
    }

    public static String strDuplicates(String s) {
        String str = "";
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (str.indexOf(c) == -1) {
                str = str + c;
            }
        }
        return str;
    }

    public static void  countFreq(char[] ch){
        int[] count = new int[26];

        for(char c : ch){
            count[c-'a']++;
        }

        for(int i = 0; i<26; i++){
            if(count[i]>0){
                System.out.println((char)(i+'a') + "->" + count[i]);
            }
        }

    }

    public static void countFreqInWord(String s){
        int[] freq = new int[26];
        for(char c : s.toCharArray()){
            if(c !=' '){
                freq[c-'a']++;
            }
        }
         for(int i = 0; i<26; i++){
            if(freq[i]>0){
                System.out.println((char)(i+'a') + "->" + freq[i]);
            }
        }
    }

    public static void countFreqOfNumeric(int[] arr){
        int[] freq = new int[100];

        for(int num : arr){
            freq[num]++;
        }

        for(int i = 0; i<100; i++){
            if(freq[i]>0){
                System.out.println(i+  "->" + freq[i]);
            }
        }

    }

    public static void countFreqByMap(String s){
     HashMap<Character,Integer> hm =  new HashMap<>();

     for(char ch : s.toCharArray()){
        hm.put(ch, hm.getOrDefault(ch, 0)+1);
     }

     for(Map.Entry<Character,Integer> entry : hm.entrySet()){
        System.out.println(entry.getKey() + " -> " + entry.getValue());
     }

    }

    public static void main(String[] args) {

        String str = "aaabbcaa";
        printPattern(str);
        System.out.println(getReverse(str));

        String s = "java is a good language ";
        System.out.println(reverseWord(s));

        // System.out.println(s.length());

        String s1 = "banana";
        System.out.println(strDuplicates(s1));

        char[] arr = {'a','b','c','d','a','a','a','b','b'};
        // countFreq(arr);

        // countFreqInWord(s);

        int[] arr1= {10,20,10,21,11,22,3,1,3,2,33,22,3,2,1,22,33,99};
        // countFreqOfNumeric(arr1);

        countFreqByMap(s1);

    }
}
