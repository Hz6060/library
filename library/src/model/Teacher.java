package model;

public class Teacher extends User {
    private String teacherId;

    public Teacher(String id, String name, String teacherId) {
        super(id, name, 10); // 文档未指定具体上限，通常高于学生，设为10
        this.teacherId = teacherId;
    }

    @Override
    public String getUserType() { return "TEACHER"; }

    @Override
    public boolean canBorrow() { return !hasReachedBorrowLimit(); }

    @Override
    public int getBorrowLimit() { return maxBorrowLimit; }

    public String getTeacherId() { return teacherId; }
    public void setTeacherId(String teacherId) { this.teacherId = teacherId; }
}