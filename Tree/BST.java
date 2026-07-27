
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class BST {
    public class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            left = right = null;
        }
    }

    Node root;

    public int height(Node root) {
        if (root == null) {
            return 0;
        }

        int left = height(root.left);
        int right = height(root.right);

        return Math.max(left, right) + 1;
    }

    public Node insert(Node root, int data) {
        if (root == null)
            return new Node(data);

        if (data < root.data)
            root.left = insert(root.left, data);
        else
            root.right = insert(root.right, data);

        return root;
    }

    public void inOrder(Node root) {
        if (root == null)
            return;

        inOrder(root.left);
        System.out.print(root.data + " ");
        inOrder(root.right);
    }

    public void postOrder(Node root) {
        if (root == null)
            return;

        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.data + " ");
    }

    public void preOrder(Node root) {
        if (root == null)
            return;

        System.out.print(root.data + " ");
        inOrder(root.left);
        inOrder(root.right);
    }

    public boolean search(Node root, int val) {
        if (root == null)
            return false;

        if (root.data == val)
            return true;

        if (val < root.data)
            return search(root.left, val);

        return search(root.right, val);
    }

    public void bfs(Node root) {
        Queue<Node> q = new LinkedList<>();

        q.offer(root);

        while (!q.isEmpty()) {
            Node curr = q.poll();

            System.out.print(curr.data + " ");

            if (curr.left != null)
                q.offer(curr.left);

            if (curr.right != null)
                q.offer(curr.right);
        }
    }

    public void dfs(Node root) {
        if (root == null)
            return;

        Stack<Node> s1 = new Stack<>();

        s1.push(root);

        while (!s1.isEmpty()) {
            Node curr = s1.pop();

            System.out.print(curr.data + " ");

            if (curr.right != null)
                s1.push(curr.right);
            if (curr.left != null)
                s1.push(curr.left);

        }
    }

    public static void main(String[] args) {

        BST tree = new BST();

        tree.root = tree.insert(tree.root, 1);

        tree.root = tree.insert(tree.root, 2);
        tree.root = tree.insert(tree.root, 3);
        tree.root = tree.insert(tree.root, 4);
        tree.root = tree.insert(tree.root, 5);
        tree.root = tree.insert(tree.root, 6);
        tree.root = tree.insert(tree.root, 7);
        tree.root = tree.insert(tree.root, 8);

        System.out.println(tree.height(tree.root));

        System.out.println("InOder traversal :");
        tree.inOrder(tree.root);
        System.out.println();
        System.out.println("PreOrder traversal : ");

        tree.preOrder(tree.root);
        System.out.println();
        System.out.println(tree.search(tree.root, 80));

        tree.postOrder(tree.root);

        System.out.println("Bfs traversal : ");
        tree.bfs(tree.root);

        System.out.println("dfs traversal : ");
        tree.dfs(tree.root);

    }
}
