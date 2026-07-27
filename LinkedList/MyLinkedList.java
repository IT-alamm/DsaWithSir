public class MyLinkedList {
    public class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public Node head;

    public void addFirst1(int data) {
        // create node;
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }

        // link new Node

        newNode.next = head;

        // assign head to newNode;

        head = newNode;
    }

    public void addLast(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
    }

    public void add(int idx, int data) {
        Node newNode = new Node(data);
        if (idx == 0) {
            addFirst1(data);
            return;
        }
        Node temp = head;
        int i = 0;
        while (i < idx - 1) {
            temp = temp.next;
            i++;
        }

        // i = idx-1
        newNode.next = temp.next;
        temp.next = newNode;
    }

    public int getlength() {
        if (head == null) {
            return 0;
        }
        Node temp = head;
        int count = 0;
        while (temp != null) {
            count++;
            temp = temp.next;
        }
        return count;
    }

    public void printValues() {
        if (head == null) {
            System.out.println("null");
        }
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public int removeFirst() {

        if (head == null) {
            System.out.println("null");
        } else if (getlength() == 1) {
            int val = head.data;
            head = null;
            return val;
        }
        Node temp = head;
        int val = temp.data;
        head = temp.next;
        return val;
    }

    public int itrSearch(int key) {
        Node temp = head;
        int i = 0;
        while (temp != null) {
            if (temp.data == key) {
                return i;
            }
            temp = temp.next;
            i++;
        }
        return -1;
    }

    public void reverseLinkedList() {
        Node prev = null;
        Node curr = head;

        while (curr != null) {
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;
    }

    public void deletenthFromNode(int n) {
        int sz = 0;
        Node temp = head;
        while (temp != null) {
            temp = temp.next;
            sz++;
        }

        if(n == sz){  // removeFirst
            head = head.next;
            return; 
        }

        Node prev = head;
        int i = 1;
        int iToFind = sz-n;
        while(i<iToFind){
            prev = prev.next;
            i++;
        }
        prev.next = prev.next.next;
        return;
    }

    public Node findMid(Node head){
        Node slow = head;
        Node fast = head;

        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    public boolean isPalindrome(){
        if(head == null || head.next == null){
            return true;
        }

        // step 1 : find mid 
        Node mid = findMid(head);

        // step 2 : reverse 2nd half 

        Node prev = null;
        Node curr = mid;

        while(curr !=null){
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        // step 3: compare 1st half and 2nd half

        Node left = head;
        Node right = prev;

        while(right!=null){
            if(left.data != right.data)
                return false;
            left = left.next;
            right = right.next;
        }
        return true;
    }

    public static void main(String[] args) {

        MyLinkedList ll = new MyLinkedList();
        ll.addFirst1(1);
        // ll.addFirst1(2);
        ll.addFirst1(2);
        ll.addFirst1(1);
        // ll.addFirst1(1);


        // ll.printValues();

        // ll.addLast(4);

        // ll.add(2, 9);

        // ll.printValues();

        // System.out.println(ll.getlength());

        // ll.removeFirst();

        // ll.printValues(); // 2 ,9,1,4

        // System.out.println(ll.itrSearch(9));
        // System.out.println(ll.itrSearch(11));

        // // ll.reverseLinkedList();

        // // ll.printValues(); // 2 ,9,1,4

        // ll.printValues();
        // ll.deletenthFromNode(1);
        ll.printValues();

        System.out.println(ll.isPalindrome());

        String s = "Mohan is good boy ";
        System.out.println(countWord(s));

    }

    public static int countWord(String s){
        int count = 0;
        // s = s.trim();
        for(int i = 0; i<s.length(); i++){
            char ch = s.charAt(i);
            if((i==0 && ch != ' ') ||  (ch != ' '  && s.charAt(i-1)==' ')){
                count++;
            }
        }
        return count;
    }
}
