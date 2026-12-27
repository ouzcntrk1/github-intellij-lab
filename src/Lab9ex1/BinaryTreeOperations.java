package Lab9ex1;

//Şefik Oğuzhan Cantürk
//240446032
//14.12.2026

import java.util.Scanner;

public class BinaryTreeOperations {

    // Node class
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            left = null;
            right = null;
        }
    }

    // Insert a value into the Binary Search Tree
    public static Node insert(Node root, int value) {
        if (root == null) {
            return new Node(value);
        }

        if (value < root.data) {
            root.left = insert(root.left, value);
        } else if (value > root.data) {
            root.right = insert(root.right, value);
        }

        return root;
    }

    // TODO 1: Find the height of the binary tree
    public static int height(Node root) {
        // Step 1: Base case - empty tree has height -1
        if (root == null) {
            return -1;
        }

        // Step 2: Recursively calculate the height of the left subtree
        int leftHeight = height(root.left);

        // Step 3: Recursively calculate the height of the right subtree
        int rightHeight = height(root.right);

        // Step 4 & 5: Find the maximum of the two heights, add 1, and return
        return Math.max(leftHeight, rightHeight) + 1;
    }

    // TODO 2: Interchange all left and right subtrees
    public static void interchange(Node root) {
        // Step 1: Base case
        if (root == null) {
            return;
        }

        // Step 2: Swap the left and right children of the current node
        Node temp = root.left;
        root.left = root.right;
        root.right = temp;

        // Step 3: Recursively interchange the left subtree
        interchange(root.left);

        // Step 4: Recursively interchange the right subtree
        interchange(root.right);
    }

    // TODO 3: Implement Preorder Traversal (Root -> Left -> Right)
    public static void preorder(Node root) {
        if (root == null) {
            return;
        }

        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    // TODO 4: Implement Inorder Traversal (Left -> Root -> Right)
    public static void inorder(Node root) {
        if (root == null) {
            return;
        }

        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    // TODO 5: Implement Postorder Traversal (Left -> Right -> Root)
    public static void postorder(Node root) {
        if (root == null) {
            return;
        }

        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data + " ");
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Node root = null;

        System.out.print("Enter number of nodes: ");
        int n = input.nextInt();

        System.out.println("Enter the node values:");

        for (int i = 0; i < n; i++) {
            int value = input.nextInt();
            root = insert(root, value);
        }

        System.out.println("\n--- Original Tree ---");

        System.out.print("Preorder: ");
        preorder(root);

        System.out.print("\nInorder: ");
        inorder(root);

        System.out.print("\nPostorder: ");
        postorder(root);

        System.out.println("\nHeight: " + height(root));

        // Interchange all left and right subtrees.
        interchange(root);

        System.out.println("\n--- Tree After Interchange ---");

        System.out.print("Preorder: ");
        preorder(root);

        System.out.print("\nInorder: ");
        inorder(root);

        System.out.print("\nPostorder: ");
        postorder(root);

        System.out.println("\nHeight: " + height(root));

        input.close();
    }
}