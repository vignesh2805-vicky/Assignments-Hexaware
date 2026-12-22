
import java.util.Scanner;

class Node {

    int data;
    Node left;
    Node right;

    Node(int value) {
        data = value;
        left = null;
        right = null;
    }
}

public class Main {

    // Insert a value into BST
    static Node insert(Node root, int value) {

        if (root == null) {
            return new Node(value);
        }

        if (value < root.data) {
            root.left = insert(root.left, value);
        }
        else if (value > root.data) {
            root.right = insert(root.right, value);
        }

        return root;
    }

    // Search for a hub
    static boolean search(Node root, int value) {

        if (root == null) {
            return false;
        }

        if (root.data == value) {
            return true;
        }

        if (value < root.data) {
            return search(root.left, value);
        }
        else {
            return search(root.right, value);
        }
    }

    // Find tree height
    static int height(Node root) {

        if (root == null) {
            return 0;
        }

        int left = height(root.left);
        int right = height(root.right);

        return 1 + Math.max(left, right);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Node root = null;

        System.out.print("Enter number of hubs: ");
        int n = sc.nextInt();

        System.out.println("Enter hub codes:");

        for (int i = 0; i < n; i++) {

            int value = sc.nextInt();

            root = insert(root, value);
        }

        System.out.print("Enter hub to search: ");
        int key = sc.nextInt();

        if (search(root, key)) {
            System.out.println("Hub Found");
        }
        else {
            System.out.println("Hub Not Found");
        }

        System.out.println("Tree Height: " + height(root));

        sc.close();
    }
}
