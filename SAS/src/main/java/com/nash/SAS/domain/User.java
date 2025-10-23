package com.nash.SAS.domain;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

/**
 * Represents a user that can check out books from the library
 * @author Nash
 *
 */
@Entity(name = "user_details")
public class User {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long userID;
	
	/**
	 * The users name
	 */
	private String name;
	
	/**
	 * A list of books that this user has currently checked out
	 * One user can have many books checked out at once
	 */
	@OneToMany(mappedBy = "checkedOutByUser", cascade = CascadeType.ALL)
	@JsonManagedReference
	List<Book> checkedOutBooks;

	public User() {
		super();
	}

	public User(String name) {
		super();
		this.name = name;
		this.checkedOutBooks = new ArrayList<Book>();
	}
	
	public User(String name, List<Book> checkedOut) {
		super();
		this.name = name;
		this.checkedOutBooks = checkedOut;
	}

	public Long getUserID() {
		return userID;
	}

	public void setUserID(Long userID) {
		this.userID = userID;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<Book> getCheckedOutBooks() {
		return checkedOutBooks;
	}

	public void setCheckedOutBooks(List<Book> checkedOut) {
		this.checkedOutBooks = checkedOut;
	}

	@Override
	public String toString() {
		return "User [userID=" + userID + ", name=" + name + "]";
	}
	
	
}
