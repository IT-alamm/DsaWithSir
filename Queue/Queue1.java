
import java.util.LinkedList;
import java.util.Queue;

public class Queue1 {

    public static int getHcf(int a, int b) {
        if (b == 0)
            return a;
        return getHcf(b, a % b);
    }

    public static int getHcfThree(int a, int b, int c){
        return getHcf(getHcf(a, b),c);
    }

    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        q.add(2);
        q.add(1);
        q.add(1);
        q.add(3);

        while (!q.isEmpty()) {
            System.out.println(q.peek());
            q.remove();
        }

        System.out.println(getHcf(18,48));

        System.out.println(getHcfThree(24,36,60));

    }
}
