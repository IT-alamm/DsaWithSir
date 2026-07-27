import java.util.TreeMap;
import java.util.Map;

public class HasHMap1 {
    // public static void countFreq(char[] ch) {

    // HashMap<Character, Integer> hm = new HashMap<>();

    // for (char c : ch) {
    // hm.put(c, hm.getOrDefault(c, 0) + 1);
    // }

    // for(Map.Entry<Character, Integer> e : hm.entrySet()){
    // System.out.println(e.getKey() + " , " + e.getValue());
    // }

    // }

    // public static void countFreq(String str) {

    // HashMap<Character, Integer> hm1 = new HashMap<>();

    // for (char c1 : str.toCharArray()) {
    // hm1.put(c1, hm1.getOrDefault(c1, 0) + 1);
    // }

    // for (Map.Entry<Character, Integer> e1 : hm1.entrySet()) {
    // System.out.println(e1.getKey() + " , " + e1.getValue());
    // }
    // }

    public static void countFreq(String str) {

        TreeMap<Character, Integer> tm = new TreeMap<>();

        for (char c1 : str.toCharArray()) {
            tm.put(c1, tm.getOrDefault(c1, 0) + 1);
        }

        System.out.println(tm);

        for (Map.Entry<Character, Integer> e1 : tm.entrySet()) {
            System.out.println(e1.getKey() + " , " + e1.getValue());
        }

        tm.forEach((key, value) -> System.out.println(key + "->" + value));
    }

    public static void main(String[] args) {

        char[] ch = { 'a', 'b', 'a', 'c', 'b', 'a' };

        // countFreq(ch);

        String str = "banana";
        countFreq(str);

    }
}
