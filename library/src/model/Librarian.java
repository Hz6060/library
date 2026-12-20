package model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Librarian extends User {
    private String employeeId;
    private List<Book> managedBooks = new ArrayList<>(); // 辅助管理图书列表

    public Librarian(String id, String name, String employeeId) {
        super(id, name, 0); // 管理员最大借阅上限为0
        this.employeeId = employeeId;
    }

    @Override
    public String getUserType() { return "LIBRARIAN"; }

    @Override
    public boolean canBorrow() { return false; } // 管理员不借书

    @Override
    public int getBorrowLimit() { return 0; }

    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }

    public void addBook(Book book) {
        if (book != null && !managedBooks.contains(book)) {
            managedBooks.add(book);
            System.out.println("管理员添加图书成功: " + book.getTitle());
        }
    }

    public void removeBook(String bookId) {
        managedBooks.removeIf(b -> b.getId().equals(bookId));
        System.out.println("管理员移除图书ID: " + bookId);
    }

    public double processFine(User user, LibraryItem item) {
        if (item instanceof IReturnable) {
            double fine = ((IReturnable) item).calculateFine(new Date());
            System.out.println("处理用户 " + user.getName() + " 的罚款，金额: " + fine + "元");
            return fine;
        }
        return 0.0;
    }
}