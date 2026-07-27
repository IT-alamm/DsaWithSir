
import java.util.Stack;

// package DsaWithSir.Stack;

public class PushAtBottom {
    public static void pushAtBottom(Stack<Integer> s, int data) {
        if (s.isEmpty()) {
            s.push(data);
            return;
        }
        int top = s.pop();
        pushAtBottom(s, data);
        s.push(top);
    }

    public static boolean isDuplicateParenthesis(String s) {

        Stack<Character> st = new Stack<>();

        for (char ch : s.toCharArray()) {
            if (ch == ')') { // closing
                int count = 0;
                while (st.pop() != '(') {
                    count++;
                }
                if (count < 1)
                    return true;
            } else { // opening
                st.push(ch);
            }
        }
        return false;
    }

    public static void main(String[] args) {

        Stack<Integer> s = new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);
        pushAtBottom(s, 5);

        while (!s.isEmpty()) {
            System.out.println(s.peek());
            s.pop();
        }

        String str = "(((a+b))+(a-b))";
        System.out.println(isDuplicateParenthesis(str));
    }
}
