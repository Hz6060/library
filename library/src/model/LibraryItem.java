package model;

public abstract class LibraryItem {
	private static int totalItems = 0;
	protected String id;
	protected String title;
	protected boolean available;
	
	public LibraryItem(String id , String title) {
		this.id = id;
		this.title = title;
		this.available = true;
		totalItems++;
	}
	
	public abstract String getType();
	public abstract String getDetails();
	
	public boolean isAvailable(boolean available) {
		return available;
	}
	
	public void setAvailable(boolean available) {
		this.available = available;
	}
	
	public static int getTotalItems() {
		return totalItems;
	}
	
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
}
