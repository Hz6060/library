package model;

import java.util.Calendar;
import java.util.Date;

public class Book extends LibraryItem implements IBorrowable,IReturnable{
	private String author;
	private String ISBN;
	private BookCategory category;
	private int pageCount;
	private String borrowerId;
	private Date borrowDate;
	private Date dueDate;
	
	public Book(String id, String title, String author, String ISBN, BookCategory category) {
		super(id, title);
		this.author = author;
		this.ISBN = ISBN;
		this.category = category;
		this.borrowerId = null; 
		this.borrowDate = null;
		this.dueDate = null;
	}
	
	@Override
	public boolean isOverdue(Date currentDate) {
	    // 逻辑：逾期天数大于0即视为逾期
	    return getOverdueDays(currentDate) > 0;
	}
	
	@Override
	public String getType() {
		return "BOOK";
	}
	
	@Override
	public String getDetails() {
		return String.format("ͼ��[ID:%s, ����:%s, ISBN:%s, ����:%s, ״̬:%s]", id, title, author, ISBN, category.getDescription(), available ? "�ɽ�" : "�ѽ��");
	}
	
	private int calculateBorrowDays(User user) {
		if(user instanceof Teacher) {
			if(category == BookCategory.TEXTBOOK) return 60;
			if(category == BookCategory.REFERENCE_BOOK) return 30;
			if(category == BookCategory.FICTION) return 30;
			return 60;
		}else if(user instanceof Student) {
			if(category == BookCategory.TEXTBOOK) return 60;
			if(category == BookCategory.REFERENCE_BOOK) return 0;
			if(category == BookCategory.FICTION) return 30;
			return 30;
		}
		return 0;
	}
	
	private double getFineRate() {
		if(category == null) return 0.5;
		switch(category) {
		case TEXTBOOK: return 0.3;
		case REFERENCE_BOOK: return 1.0;
		case FICTION: return 0.5;
		case PREIODICAL: return 0.8;
		default: return 0.5;
		}
	}
	
	@Override
	public boolean canBorrow(User user) {
		if(!available || user == null) return false;
		if(user.hasReachedBorrowLimit()) return false;
		if(user instanceof Student && category == BookCategory.REFERENCE_BOOK) return false;
		return calculateBorrowDays(user) > 0;
	}
	
	@Override
	public boolean borrow(User user, Date borrowDate) {
		if(!canBorrow(user)) return false;
		if(user.borrowItem()) {
			this.available = false;
			this.borrowerId = user.getId();
			this.borrowDate = borrowDate;
			int days = calculateBorrowDays(user);
			Calendar cal = Calendar.getInstance();
			cal.setTime(borrowDate);
			cal.add(Calendar.DAY_OF_MONTH, days);
			this.dueDate = cal.getTime();
			return true;
		}
		return false;
	}
	
	@Override
	public int getOverdueDays(Date currentDate) {
		if (dueDate == null || currentDate == null || !currentDate.after(dueDate)) {
			return 0;
		}
		long diffMillis = currentDate.getTime() - dueDate.getTime();
		long oneDayMillis = 24 * 60 * 60 * 1000L;
		return (int) Math.ceil((double) diffMillis / oneDayMillis);
	}
	
	@Override
	public double calculateFine(Date currentDate) {
		int overdueDays = getOverdueDays(currentDate);
		if(overdueDays <= 0) return 0.0;
		return overdueDays *getFineRate();
	}
	
	@Override
	public boolean returnItem(Date returnDate) {
		if(available || borrowerId == null) return false;
		this.available = true;
		this.borrowerId = null;
		this.borrowDate = null;
		this.dueDate = null;
		return true;
	}
	
	public String getAuthor() {
		return author;
	}
	public String getISBN() {
		return ISBN;
	}
	 public BookCategory getCategory() { 
		return category; 
	}
	 public int getPageCount() {
		return pageCount; 
	}
	 public void setPageCount(int pageCount) {
		this.pageCount = pageCount; 
	}
	@Override 
	public String getBorrowerId() {
		return borrowerId;
	}
	public void setBorrowerId(String borrowerId) {
		this.borrowerId = borrowerId; 
	}
	public Date getBorrowDate() {
		return borrowDate; 
	}
	@Override public Date getDueDate() {
		return dueDate; 
	}
}
