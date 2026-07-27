
// import java.util.Stack;

// public class ReverseStack {

//     public static void pushAtBottom(Stack<Integer> s, int data) {
//         if (s.isEmpty()) {
//             s.push(data);
//             return;
//         }
//     }

//     public static void reverseStsck(Stack<Integer> s) {

//         if (s.isEmpty()) {
//             return;
//         }
//         int top = s.pop();
//         reverseStsck(s);
//         pushAtBottom(s, top);
//     }

//     public static void printStack(Stack<Integer> s){
//         while(!s.isEmpty()){
//             System.out.println(s.pop() + " ");
             
//         }
//     }

//     public static void main(String[] args) {
//         Stack<Integer> s = new Stack<>();
//         s.push(1);
//         s.push(2);
//         s.push(3);

//         reverseStsck(s);
//         printStack(s);
        
        
        
//     }
// }


import java.util.Stack;

public class ReverseStack {

    // Function to push an element at the bottom of the stack
    public static void pushAtBottom(Stack<Integer> s, int data) {
        if (s.isEmpty()) {
            s.push(data);
            return;
        }
        int top = s.pop();             // remove top element
        pushAtBottom(s, data);         // recurse until stack becomes empty
        s.push(top);                   // push back the removed element
    }

    // Function to reverse the stack
    public static void reverseStack(Stack<Integer> s) {
        if (s.isEmpty()) {
            return;
        }
        int top = s.pop();             // pop top
        reverseStack(s);               // reverse the rest of the stack
        pushAtBottom(s, top);          // insert the popped element at the bottom
    }

    // Function to print the stack
    public static void printStack(Stack<Integer> s){
        while(!s.isEmpty()){
            System.out.println(s.pop());
        }
    }

    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);
         
        
        reverseStack(s);
        printStack(s);
    }
}
