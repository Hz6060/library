package model;

public enum BookCategory {
	TEXTBOOK("教材类"),
	REFERENCE_BOOK("参考书籍"),
	FICTION("小说类"),
	PREIODICAL("期刊类");
	
	private final String description;
	
	BookCategory(String description){
		this.description = description;
	}
	
	public String getDescription() {
		return description;
	}
}
