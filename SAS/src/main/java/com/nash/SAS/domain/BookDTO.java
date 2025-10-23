package com.nash.SAS.domain;

public class BookDTO {

	private Long id;
	
	private String title;
	
	private String author;
	
	private boolean isAvailable;
	
	private Long checkedOutByID;
	
	public BookDTO() {
		
	}

	public BookDTO(Long id, String title, String author, boolean isAvailable, Long checkedOutByID) {
		super();
		this.id = id;
		this.title = title;
		this.author = author;
		this.isAvailable = isAvailable;
		this.checkedOutByID = checkedOutByID;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public boolean isAvailable() {
		return isAvailable;
	}

	public void setAvailable(boolean isAvailable) {
		this.isAvailable = isAvailable;
	}

	public Long getCheckedOutByID() {
		return checkedOutByID;
	}

	public void setCheckedOutByID(Long checkedOutByID) {
		this.checkedOutByID = checkedOutByID;
	}
}
