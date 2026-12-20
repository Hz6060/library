package model;

public class Student extends User {
    private String studentId;

    public Student(String id, String name, String studentId) {
        super(id, name, 5); // 最大借阅上限为5
        this.studentId = studentId;
    }

    @Override
    public String getUserType() { return "STUDENT"; }

    @Override
    public boolean canBorrow() { return !hasReachedBorrowLimit(); }

    @Override
    public int getBorrowLimit() { return maxBorrowLimit; }

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
}