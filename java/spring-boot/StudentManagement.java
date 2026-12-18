import java.util.*;

class Student{
    int id, marks;
    String name;

    Student(int id, String name, int marks){
        this.name = name;
        this.id = id;
        this.marks = marks;
    }
}


public class StudentManagement{
    List<Student> studentList;
    Map<Integer, Student> studentTable;
    Set<String> studentEmail;
    PriorityQueue<Student> studentRank;

    public StudentManagement(){
        this.studentEmail = new HashSet<>();
        this.studentList = new ArrayList<>();
        this.studentTable = new HashMap<>();
        this.studentRank = new PriorityQueue<>((a, b) -> Integer.compare(b.marks, a.marks));
    }

    void addStudent(Student s, String email){
        studentList.add(s);
        studentTable.put(studentList.size()-1, s);
        studentEmail.add(email);
        studentRank.add(s);
    }
    public static void main(String args[]){
        System.out.println("Systent management Online...");


    }
}