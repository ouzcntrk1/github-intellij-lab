package Lab7ex2;

//Şefik Oğuzhan Cantürk
//240446032
//30.11.2026

public class StudentDoublyList {

    class Node {
        Student data;
        Node next;
        Node prev;

        Node(Student data) {
            this.data = data;
        }
    }

    Node head;
    Node tail;

    public void insertEnd(Student student) {
        // create new node
        Node newNode = new Node(student);

        // if list is empty set head and tail
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            // connect new node to tail and update tail
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    public Student search(int studentId) {
        Node current = head;

        // traverse list from head to find matching id
        while (current != null) {
            if (current.data.studentId == studentId) {
                return current.data;
            }
            current = current.next;
        }

        return null;
    }

    public boolean updateGrade(int studentId, int newGrade) {
        // find student first
        Student s = search(studentId);

        if (s != null) {
            s.grade = newGrade;
            return true;
        }

        return false;
    }

    public boolean delete(int studentId) {
        Node current = head;

        // find the node to delete
        while (current != null && current.data.studentId != studentId) {
            current = current.next;
        }

        // student not found
        if (current == null) {
            return false;
        }

        // if node is head update head
        if (current == head) {
            head = current.next;
        } else {
            current.prev.next = current.next;
        }

        // if node is tail update tail
        if (current == tail) {
            tail = current.prev;
        } else {
            current.next.prev = current.prev;
        }

        return true;
    }

    public void displayForward() {
        Node current = head;

        System.out.println("\nStudent Records (Forward):");

        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    public void selectionSort() {
        Node current = head;

        while (current != null) {
            // assume current node has minimum grade
            Node minNode = current;
            Node temp = current.next;

            // find the node with smallest grade in remaining list
            while (temp != null) {
                if (temp.data.grade < minNode.data.grade) {
                    minNode = temp;
                }
                temp = temp.next;
            }

            // swap student objects
            Student tempData = current.data;
            current.data = minNode.data;
            minNode.data = tempData;

            current = current.next;
        }
    }

    public void insertionSort() {
        if (head == null) {
            return;
        }

        Node current = head.next;

        while (current != null) {
            Student key = current.data;
            Node prevNode = current.prev;

            // shift larger grades to the right
            while (prevNode != null && prevNode.data.grade > key.grade) {
                prevNode.next.data = prevNode.data;
                prevNode = prevNode.prev;
            }

            // place key in correct position
            if (prevNode == null) {
                head.data = key;
            } else {
                prevNode.next.data = key;
            }

            current = current.next;
        }
    }
}
