package com.nash.SAS.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nash.SAS.domain.Book;
import com.nash.SAS.domain.BookDTO;
import com.nash.SAS.domain.UserDTO;
import com.nash.SAS.exception.ResourceNotFoundException;
import com.nash.SAS.exception.UnavailableCheckoutException;
import com.nash.SAS.service.LibraryService;

/**
 * A REST controller that exposes endpoints for interacting with the library
 * system
 * 
 * This controller allows people to view user and book info as well as check in
 * and check out books of their choosing
 * 
 * @author Nash
 *
 */
@RestController
public class LibraryController {

	@Autowired
	private LibraryService service;

	/**
	 * A method that allows the library to get the checked out books of a chosen
	 * user
	 * 
	 * @param userID the ID of the user whose checked out books have been requested
	 * @return a list of books that the given user has checked out
	 * @throws ResourceNotFoundException the given userID does not match any found
	 *                                   in the DB
	 */
	@GetMapping("/users/books/{userID}")
	public ResponseEntity<List<Book>> getUserBookList(@PathVariable Long userID) throws ResourceNotFoundException {
		List<Book> books = service.getUserBookList(userID);
		return ResponseEntity.ok(books);
	}

	/**
	 * A method that allows the library to get the info of a given user
	 * 
	 * @param userID the ID of the user that has been requested
	 * @return a user DTO that contains the info of the requested user
	 * @throws ResourceNotFoundException the given userID does not match any found
	 *                                   in the DB
	 */
	@GetMapping("/users/{userID}")
	public ResponseEntity<UserDTO> getUserInfo(@PathVariable Long userID) throws ResourceNotFoundException {
		UserDTO userDTO = service.getUserInfo(userID);
		return ResponseEntity.ok(userDTO);
	}

	/**
	 * A method that allows the library to check if a book is available for checkout
	 * Could be useful in feature improvements such as a Hold List
	 * 
	 * @param bookID the ID of the book that the library wants status on
	 * @return a DTO of the requested book
	 * @throws ResourceNotFoundException the requested bookID cannot be found
	 */
	@GetMapping("/books/{bookID}")
	public ResponseEntity<BookDTO> getBook(@PathVariable Long bookID) throws ResourceNotFoundException {
		BookDTO bookDTO = service.getBook(bookID);
		return ResponseEntity.ok(bookDTO);

	}

	/**
	 * A method that allows the library to check out books
	 * 
	 * @param bookID the ID of the book that the library wants to checkout
	 * @param userID the ID of the user that has requested the checkout
	 * @return a string message confirming if the book has been checked out or not
	 * @throws ResourceNotFoundException    the requested user or book ID cannot be
	 *                                      found in the DB
	 * @throws UnavailableCheckoutException the requested book cannot be checked out
	 */
	@PostMapping("/books/{bookID}/checkout/{userID}")
	public ResponseEntity<BookDTO> checkoutBook(@PathVariable Long bookID, @PathVariable Long userID)
			throws ResourceNotFoundException, UnavailableCheckoutException {
		BookDTO bookDTO = service.checkoutBook(bookID, userID);
		return ResponseEntity.ok(bookDTO);
	}

	/**
	 * A method that allows the library to return books
	 * 
	 * @param bookID the ID of the book to return
	 * @return a string message that confirms if the book has been successfully
	 *         returned
	 * @throws ResourceNotFoundException    the requested book ID cannot be found in
	 *                                      the DB
	 * @throws UnavailableCheckoutException the requested book cannot be returned
	 */
	@PostMapping("/books/{bookID}/return")
	public ResponseEntity<BookDTO> returnBook(@PathVariable Long bookID)
			throws ResourceNotFoundException, UnavailableCheckoutException {
		BookDTO bookDTO = service.returnBook(bookID);
		return ResponseEntity.ok(bookDTO);

	}

}
