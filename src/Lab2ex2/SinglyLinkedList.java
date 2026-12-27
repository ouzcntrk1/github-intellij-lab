package Lab2ex2;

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

    // delete the middle node
    public void deleteMiddle() {
        // if list is empty
        if (head == null) {
            return;
        }

        // if there is only one node
        if (head.next == null) {
            head = null;
            return;
        }

        // count total nodes
        int count = 0;
        Node temp = head;
        while (temp != null) {
            count++;
            temp = temp.next;
        }

        int mid = count / 2;

        // go to the node just before middle
        temp = head;
        for (int i = 0; i < mid - 1; i++) {
            temp = temp.next;
        }

        // skip the middle node
        temp.next = temp.next.next;
    }

    public Node getHead() {
        return head;
    }
}