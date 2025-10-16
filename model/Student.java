package model;

public class Student {
    private String name;
    private String rollNo;
    private String marks;

    public Student(String name, String rollNo, String marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getRollNo() {
        return rollNo;
    }

    public String getMarks() {
        return marks;
    }

    @Override
    public String toString() {
        return "Student [Name=" + name + ", RollNo=" + rollNo + ", Marks=" + marks + "]";
    }
}
