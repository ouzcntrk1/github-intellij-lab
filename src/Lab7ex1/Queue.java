package Lab7ex1;

//Şefik Oğuzhan Cantürk
//240446032
//30.11.2026

public class Queue {
    private Node front;
    private Node rear;

    public Queue() {
        front = null;
        rear = null;
    }

    public void enqueue(int value) {
        // create new node
        Node newNode = new Node(value);

        // if queue is empty both front and rear point to new node
        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            // add to the end and update rear
            rear.next = newNode;
            rear = newNode;
        }
    }

    public int dequeue() {
        // check if queue is empty
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return -1;
        }

        // save front value and move front to next
        int temp = front.data;
        front = front.next;

        // if queue became empty update rear too
        if (front == null) {
            rear = null;
        }

        return temp;
    }

    public boolean isEmpty() {
        // return true if front is null
        return front == null;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Empty");
            return;
        }

        Node current = front;

        while (current != null) {
            System.out.print(current.data);

            if (current.next != null) {
                System.out.print(" -> ");
            }

            current = current.next;
        }

        System.out.println();
    }
}