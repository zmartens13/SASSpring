package com.nash.SAS.domain;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

/**
 * Represents a book that can be checked out from the library
 * @author Nash
 *
 */
@Entity
public class Book {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long bookID;

	/**
	 * The title of the book
	 */
	private String title;

	/**
	 * The name of the books author
	 */
	private String author;

	/**
	 * A boolean that indicates if the book is available for checkout
	 */
	private boolean isAvailable;
	
	/**
	 * The user that currently has this book checked out
	 * Many books can be checked out to one user
	 */
	@ManyToOne
	@JoinColumn(name = "user_id", nullable = true)
	@JsonBackReference
	private User checkedOutByUser;

	public Book() {
		super();
	}

	public Book(String title, String author, boolean isAvailable) {
		super();
		this.title = title;
		this.author = author;
		this.isAvailable = isAvailable;
	}

	public Long getBookID() {
		return bookID;
	}

	public void setBookID(Long bookID) {
		this.bookID = bookID;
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

	public User getCheckedOutByUser() {
		return checkedOutByUser;
	}

	public void setCheckedOutByUser(User checkedOutByUser) {
		this.checkedOutByUser = checkedOutByUser;
	}

	@Override
	public String toString() {
		return "Book [bookID=" + bookID + ", title=" + title + ", author=" + author + ", isAvailable=" + isAvailable
				+ ", checkedOutBy=" + checkedOutByUser + "]";
	}
	
	

}
