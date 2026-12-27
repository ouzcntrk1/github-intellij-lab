package Lab7ex1;

//Şefik Oğuzhan Cantürk
//240446032
//30.11.2026

public class ReverseQueueDemo {

    public static void reverseQueue(Queue queue1, Queue queue2) {
        // stop when queue1 has no elements left
        if (queue1.isEmpty()) {
            return;
        }

        // take the first element out
        int value = queue1.dequeue();

        // call function again for remaining elements
        reverseQueue(queue1, queue2);

        // add elements to queue2 while returning from recursion
        queue2.enqueue(value);
    }

    public static void main(String[] args) {

        Queue queue1 = new Queue();
        Queue queue2 = new Queue();

        // adding numbers to queue1
        queue1.enqueue(10);
        queue1.enqueue(20);
        queue1.enqueue(30);
        queue1.enqueue(40);
        queue1.enqueue(50);

        System.out.println("Original Queue:");
        queue1.display();

        // reverse queue1 into queue2
        reverseQueue(queue1, queue2);

        System.out.println("\nReversed Queue:");
        queue2.display();
    }
}
