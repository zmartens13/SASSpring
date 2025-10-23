package com.nash.SAS.domain;

import java.util.List;

/**
 * Data Transfer Object (DTO)
 * 
 * This DTO avoids exposing the full User entity and prevents circular
 * references during JSON serialization and toString operations that lead to
 * infinite loops in testing
 */
public class UserDTO {

	/**
	 * The unique ID number given to each user
	 */
	private Long id;

	/**
	 * The name of the user
	 */
	private String name;

	/**
	 * A list of titles of the books the user has checked out
	 */
	private List<String> bookTitles;

	public UserDTO() {

	}

	public UserDTO(Long id, String name, List<String> bookTitles) {
		super();
		this.id = id;
		this.name = name;
		this.bookTitles = bookTitles;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<String> getBookTitles() {
		return bookTitles;
	}

	public void setBookTitles(List<String> bookTitles) {
		this.bookTitles = bookTitles;
	}

	@Override
	public String toString() {
		return "UserDTO [id=" + id + ", name=" + name + ", bookTitles=" + bookTitles + "]";
	}

}
