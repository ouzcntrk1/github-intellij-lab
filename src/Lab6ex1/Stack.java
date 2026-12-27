package Lab6ex1;

//Şefik Oğuzhan Cantürk
//240446032
//23.11.2026

public class Stack {

    private Node top;

    public Stack() {
        top = null;
    }

    // STEP 1: Implement push()
    public void push(String value) {
        Node newNode = new Node(value);
        newNode.next = top;
        top = newNode;
    }

    // STEP 2: Implement pop()
    public String pop() {
        if (isEmpty()) {
            return null;
        }
        String data = top.data;
        top = top.next;
        return data;
    }

    // STEP 3: Implement peek()
    public String peek() {
        if (isEmpty()) {
            return null;
        }
        return top.data;
    }

    // STEP 4: Implement isEmpty()
    public boolean isEmpty() {
        return top == null;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Empty");
            return;
        }

        Node current = top;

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