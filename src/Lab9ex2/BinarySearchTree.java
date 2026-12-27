package Lab9ex2;

//Şefik Oğuzhan Cantürk
//240446032
//14.12.2026

import java.util.Scanner;

public class BinarySearchTree {

    // Step 1: Node class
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

    // Step 2: Implement insertion
    public static Node insert(Node node, int value) {
        // TODO 1: Check whether node is null. If it is, create a new node.
        if (node == null) {
            return new Node(value);
        }

        // TODO 2: If value is smaller than node.data, recursively insert into the left subtree.
        if (value < node.data) {
            node.left = insert(node.left, value);
        }
        // TODO 3: If value is greater than node.data, recursively insert into the right subtree.
        else if (value > node.data) {
            node.right = insert(node.right, value);
        }

        // TODO 4: Return node.
        return node;
    }

    // Step 3: Implement findMin()
    public static Node findMin(Node node) {
        // Continue moving to the left child while a left child exists.
        while (node.left != null) {
            node = node.left;
        }
        // Return the smallest node.
        return node;
    }

    // Step 4: Implement deletion
    public static Node delete(Node node, int value) {
        // TODO 7: If node is null, return null.
        if (node == null) {
            return null;
        }

        // TODO 8: Search for the value to be deleted
        if (value < node.data) {
            node.left = delete(node.left, value);
        } else if (value > node.data) {
            node.right = delete(node.right, value);
        } else {
            // Node has been found (value == node.data)

            // CASE 1: Leaf node (no children)
            if (node.left == null && node.right == null) {
                return null;
            }

            // CASE 2: One child
            if (node.left == null) {
                return node.right;
            }
            if (node.right == null) {
                return node.left;
            }

            // CASE 3: Two children
            Node successor = findMin(node.right);
            node.data = successor.data;
            node.right = delete(node.right, successor.data);
        }

        // TODO 13: Return node.
        return node;
    }

    // Step 5: Implement inorder and preorder traversal
    public static void inorder(Node root) {
        if (root == null) {
            return;
        }

        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public static void preorder(Node root) {
        if (root == null) {
            return;
        }

        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Node root = null;

        // Read number of elements
        System.out.print("Enter the number of elements: ");
        int n = input.nextInt();

        // Insert elements
        System.out.println("Enter " + n + " elements:");

        for (int i = 0; i < n; i++) {
            int value = input.nextInt();

            // Insert value into the BST.
            root = insert(root, value);
        }

        // Display initial tree with inorder and preorder
        System.out.println("\nInitial BST:");

        System.out.print("Inorder: \n");
        inorder(root);

        System.out.println("\nPreorder: ");
        preorder(root);

        // Case 1: Delete a leaf node (20)
        System.out.print("\n\nEnter a leaf node to delete: ");
        int leafValue = input.nextInt();

        // TODO 25: Delete the leaf node.
        root = delete(root, leafValue);

        System.out.println("After deleting the leaf node:");
        System.out.print("Inorder: ");
        inorder(root);

        // Case 2: Delete a node with one child (60)
        System.out.print("\n\nEnter a node with one child to delete: ");
        int oneChildValue = input.nextInt();

        // Delete the node with one child.
        root = delete(root, oneChildValue);

        System.out.println("After deleting the node with one child:");
        System.out.print("Inorder: ");
        inorder(root);

        // Case 3: Delete a node with two children (70)
        System.out.print("\n\nEnter a node with two children to delete: ");
        int twoChildrenValue = input.nextInt();

        // Delete the node with two children.
        root = delete(root, twoChildrenValue);

        System.out.println("After deleting the node with two children:");
        System.out.print("Inorder: ");
        inorder(root);

        // Display final tree
        System.out.println("\n\nFinal BST:");

        System.out.print("Preorder: ");
        preorder(root);

        input.close();
    }
}
