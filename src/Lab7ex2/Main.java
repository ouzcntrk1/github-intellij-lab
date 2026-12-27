package Lab7ex2;

//Şefik Oğuzhan Cantürk
//240446032
//30.11.2026

public class Main {

    public static void main(String[] args) {

        StudentQueue waitingQueue = new StudentQueue();
        StudentDoublyList studentList = new StudentDoublyList();

        // create five student objects
        Student s1 = new Student(24444001, "Ali", 0);
        Student s2 = new Student(24444002, "Ayse", 0);
        Student s3 = new Student(24444003, "Mehmet", 0);
        Student s4 = new Student(24444004, "Zeynep", 0);
        Student s5 = new Student(24444005, "Can", 0);

        // insert all students into studentList
        studentList.insertEnd(s1);
        studentList.insertEnd(s2);
        studentList.insertEnd(s3);
        studentList.insertEnd(s4);
        studentList.insertEnd(s5);

        // enqueue all students into waitingQueue
        waitingQueue.enqueue(s1);
        waitingQueue.enqueue(s2);
        waitingQueue.enqueue(s3);
        waitingQueue.enqueue(s4);
        waitingQueue.enqueue(s5);

        // display initial waiting queue
        waitingQueue.display();

        // grade the first three students
        System.out.println("\n--- Grading Assignments ---");
        int[] newGrades = {80, 95, 65};

        for (int i = 0; i < 3; i++) {
            Student gradedStudent = waitingQueue.dequeue();
            if (gradedStudent != null) {
                studentList.updateGrade(gradedStudent.studentId, newGrades[i]);
                System.out.println(gradedStudent.name + " graded: " + newGrades[i]);
            }
        }

        // display remaining waiting queue
        waitingQueue.display();

        // search for student ID 24444004
        System.out.println("\n--- Search Student ---");
        Student found = studentList.search(24444004);
        if (found != null) {
            System.out.println("Student found: " + found);
        } else {
            System.out.println("Student not found.");
        }

        // delete student ID 24444005
        System.out.println("\n--- Delete Student ---");
        if (studentList.delete(24444005)) {
            System.out.println("Student 24444005 deleted successfully.");
        } else {
            System.out.println("Student not found.");
        }

        // display all student records
        studentList.displayForward();

        // sort using selection sort and display
        System.out.println("\n--- Selection Sort Result ---");
        studentList.selectionSort();
        studentList.displayForward();

        // sort using insertion sort and display
        System.out.println("\n--- Insertion Sort Result ---");
        studentList.insertionSort();
        studentList.displayForward();
    }
}
