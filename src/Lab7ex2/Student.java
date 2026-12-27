package Lab7ex2;

//Şefik Oğuzhan Cantürk
//240446032
//30.11.2026

class Student {
    int studentId;
    String name;
    int grade;

    public Student(int studentId, String name, int grade) {
        this.studentId = studentId;
        this.name = name;
        this.grade = grade;
    }

    public String toString() {
        return studentId + " - " + name + " - " + grade;
    }
}
