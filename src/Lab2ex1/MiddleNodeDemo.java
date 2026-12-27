package Lab2ex1;

//Şefik Oğuzhan Cantürk
//240446032
//12.10.2026

public class MiddleNodeDemo {

    public static void main(String[] args) {

        System.out.println("=== Find Middle Node Demo ===");
        System.out.println();

        // odd number of nodes
        SinglyLinkedList list1 = new SinglyLinkedList();
        list1.add(1);
        list1.add(2);
        list1.add(3);
        list1.add(4);
        list1.add(5);

        System.out.println("List 1:");
        list1.display();
        Node mid1 = list1.findMiddle();
        System.out.println("Middle Node: " + mid1.data);
        System.out.println();

        // even number of nodes
        SinglyLinkedList list2 = new SinglyLinkedList();
        list2.add(10);
        list2.add(20);
        list2.add(30);
        list2.add(40);
        list2.add(50);
        list2.add(60);

        System.out.println("List 2:");
        list2.display();
        Node mid2 = list2.findMiddle();
        System.out.println("Middle Node: " + mid2.data);
        System.out.println();
    }
}