// package DsaWithSir.HashMap;

// its example of of hashmap 


import java.util.*;

public class HashMapFunctions {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();

        // Adding
        map.put(1, "Apple");
        map.put(2, "Banana");
        map.putIfAbsent(3, "Mango");

        // Accessing
        System.out.println(map.get(1));              // Apple
        System.out.println(map.getOrDefault(4, "NA"));// NA

        // Checking
        System.out.println(map.containsKey(2));     // true
        System.out.println(map.containsValue("Mango")); // true
        System.out.println(map.size());             // 3

        // Replacing
        map.replace(2, "Orange");
        System.out.println(map.get(2));             // Orange

        // Iterating
        for (Map.Entry<Integer, String> e : map.entrySet()) {
            System.out.println(e.getKey() + " => " + e.getValue());
        }

        // Removing
        map.remove(3);
        System.out.println(map); // {1=Apple, 2=Orange}

        // Clearing
        map.clear();
        System.out.println(map.isEmpty()); // true
    }
}
