package Lab7ex2;

//Şefik Oğuzhan Cantürk
//240446032
//30.11.2026

public class StudentQueue {

    class Node {
        Student data;
        Node next;

        Node(Student data) {
            this.data = data;
        }
    }

    Node front;
    Node rear;

    public boolean isEmpty() {
        // check if front is null
        return front == null;
    }

    public void enqueue(Student s) {
        // create a new node
        Node newNode = new Node(s);

        // if queue is empty both front and rear point to newNode
        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            // connect rear to newNode and update rear
            rear.next = newNode;
            rear = newNode;
        }
    }

    public Student dequeue() {
        // if queue is empty return null
        if (isEmpty()) {
            return null;
        }

        // save front student and move front to next
        Student removed = front.data;
        front = front.next;

        // if queue became empty update rear to null
        if (front == null) {
            rear = null;
        }

        return removed;
    }

    public void display() {
        Node current = front;

        System.out.println("\nWaiting Queue:");

        if (isEmpty()) {
            System.out.println("No students are waiting.");
            return;
        }

        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}
