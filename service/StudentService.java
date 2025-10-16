package service;

import java.util.ArrayList;
import java.util.List;
import model.Student;

public class StudentService {
    private List<Student> students;

    public StudentService() {
        students = new ArrayList<>();
    }

    public void addStudent(Student s) {
        students.add(s);
    }

    public List<Student> getAllStudents() {
        return students;
    }

    public void clearAll() {
        students.clear();
    }
}
