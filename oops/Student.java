
import java.util.HashMap;
import java.util.Map;

public class Student {
    int id;
    String name;

    Student(Student s) {
        this.id = s.id;
        this.name = s.name;
    }

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void display() {
        System.out.println("Id : " + id + " , " + "Name : " + name);
    }

    public static void traverseMap(Map<Integer, String> map) {
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }

    public static void traverseMap() {

        Map<Integer, String> map = new HashMap<>();
        map.put(1, "Java");
        map.put(2, "Spring");

        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }

    public static void main(String[] args) {
        // Student s1 = new Student(23,"Alam");
        // Student s2 = new Student(s1);

        // s1.display();
        // s2.display();

        Map<Integer, String> map = new HashMap<>();
        map.put(1, "Java");
        map.put(2, "Spring");

        // for (Map.Entry<Integer, String> entry : map.entrySet()) {
        // System.out.println(entry.getKey() + " = " + entry.getValue());
        // }

        for (Integer key : map.keySet()) {
        System.out.println(key + " = " + map.get(key));
        }

        // for (String value : map.values()) {
        // System.out.println(value);
        // }
        // map.forEach((key, value) ->
        // System.out.println(key + " = " + value));

        // traverseMap(map);
        // traverseMap();

    }
}
