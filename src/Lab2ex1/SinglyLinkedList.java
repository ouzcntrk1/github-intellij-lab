package Lab2ex1;

//Şefik Oğuzhan Cantürk
//240446032
//12.10.2026

public class SinglyLinkedList {

    private Node head;

    public SinglyLinkedList() {
        head = null;
    }

    // add new node at the end
    public void add(int data) {
        Node newNode = new Node(data);

        // if list is empty
        if (head == null) {
            head = newNode;
            return;
        }

        // go to the last node
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
    }

    // print the list
    public void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " --> ");
            temp = temp.next;
        }
        System.out.println("NULL");
    }

    // find middle node by counting first
    public Node findMiddle() {
        if (head == null) {
            return null;
        }

        int count = 0;
        Node temp = head;

        // count total nodes
        while (temp != null) {
            count++;
            temp = temp.next;
        }

        int mid = count / 2;

        // move to middle index
        temp = head;
        for (int i = 0; i < mid; i++) {
            temp = temp.next;
        }

        return temp;
    }

    public Node getHead() {
        return head;
    }
}