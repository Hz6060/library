package model;

public abstract class User {
	protected String id;
	protected String name;
	protected int borrowedCount = 0;
	protected int maxBorrowLimit;
	
	public User(String id, String name, int maxBorrowLimit) {
		this.id = id;
		this.name = name;
		this.maxBorrowLimit = maxBorrowLimit;
	}
	
	public abstract String getUserType();
	public abstract boolean canBorrow();
	public abstract int getBorrowLimit();
	
	public String getInfo() {
		return "用户类型：" + getUserType() + "，ID：" + id + "，姓名：" + name + "，已借数量：" + borrowedCount + "/" + maxBorrowLimit;
	}
	
	public boolean hasReachedBorrowLimit() {
		return borrowedCount >= maxBorrowLimit;
	}
	
	public boolean borrowItem() {
		if(canBorrow() && !hasReachedBorrowLimit()) {
			borrowedCount++;
			return true;
		}
		return false;
	}
	
	public void returnItem() {
		if(borrowedCount > 0) {
			borrowedCount--;
		}
	}
	
	public String getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public int getBorrowedCount() {
		return borrowedCount;
	}
}
