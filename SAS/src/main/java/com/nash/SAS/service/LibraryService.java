package com.nash.SAS.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.nash.SAS.domain.Book;
import com.nash.SAS.domain.BookDTO;
import com.nash.SAS.domain.User;
import com.nash.SAS.domain.UserDTO;
import com.nash.SAS.exception.ResourceNotFoundException;
import com.nash.SAS.exception.UnavailableCheckoutException;
import com.nash.SAS.repository.BookRepository;
import com.nash.SAS.repository.UserRepository;

/**
 * A service class to handle library operations like book checkout and return
 * 
 * This layer contains most of the business logic such as handling the
 * relationship between User and Book, as well as the edge cases of checkinng
 * out an unavailable book
 * 
 * All data layer actions are done using the Book and User repository classes
 * 
 * Transactional methods guarantee data consistency
 * 
 * @author Nash
 *
 */
@Component
public class LibraryService {

	@Autowired
	private BookRepository bookDao;

	@Autowired
	private UserRepository userDao;

	/**
	 * Retrieves the list of books the given user has checked out
	 * 
	 * @param userID the ID of the requested user
	 * @return a list of the books the user has checked out
	 */
	public List<Book> getUserBookList(Long userID) {
		User user = userDao.findById(userID)
				.orElseThrow(() -> new ResourceNotFoundException("User not found: " + userID));

		List<Book> usersBooks = user.getCheckedOutBooks();

		return usersBooks;
	}

	/**
	 * Retrieves the name and checked out book titles of a given user
	 * 
	 * @param userID the ID of the requested user
	 * @return a UserDTO containing the users ID, name, and checked out book titles
	 */
	public UserDTO getUserInfo(Long userID) {
		User user = userDao.findById(userID)
				.orElseThrow(() -> new ResourceNotFoundException("User not found: " + userID));
		List<String> bookTitles = user.getCheckedOutBooks().stream().map(Book::getTitle).toList();

		UserDTO dto = new UserDTO(user.getUserID(), user.getName(), bookTitles);
		return dto;
	}

	/**
	 * Check out a book to a user from the library
	 * 
	 * @param bookID the ID of the book to checkout
	 * @param userID the ID of the user to give the book to
	 */
	@Transactional
	public BookDTO checkoutBook(Long bookID, Long userID) {
		Book book = bookDao.findById(bookID)
				.orElseThrow(() -> new ResourceNotFoundException("Book not found: " + bookID));

		User user = userDao.findById(userID)
				.orElseThrow(() -> new ResourceNotFoundException("User not found: " + userID));

		if (!(book.isAvailable())) {
			String borrowerName = book.getCheckedOutByUser() != null ? book.getCheckedOutByUser().getName()
					: "Unknown User";
			throw new UnavailableCheckoutException("This book has already been checked out by " + borrowerName);
		}

		user.getCheckedOutBooks().add(book);
		book.setAvailable(false);
		book.setCheckedOutByUser(user);

		bookDao.save(book);
		userDao.save(user);
		return new BookDTO(book.getBookID(), book.getTitle(), book.getAuthor(), book.isAvailable(),
				book.getCheckedOutByUser().getUserID());
	}

	/**
	 * Return a book from a user to the library
	 * 
	 * @param bookID the ID of the book to be returned
	 */
	@Transactional
	public BookDTO returnBook(Long bookID) {
		Book book = bookDao.findById(bookID)
				.orElseThrow(() -> new ResourceNotFoundException("Book not found with ID: " + bookID));

		if (book.isAvailable()) {
			throw new UnavailableCheckoutException("Book is already returned.");
		}

		User user = book.getCheckedOutByUser();
		if (user == null) {
			throw new IllegalStateException("Checked out book has no borrower");
		}

		user.getCheckedOutBooks().remove(book);
		book.setAvailable(true);
		book.setCheckedOutByUser(null);

		bookDao.save(book);
		userDao.save(user);
		return new BookDTO(book.getBookID(), book.getTitle(), book.getAuthor(), book.isAvailable(), null);

	}

	/**
	 * Get the availability status of a book
	 * 
	 * @param bookID the ID of the book status wanted
	 * @return a DTO representation of the requested book
	 */
	public BookDTO getBook(Long bookID) {
		Book book = bookDao.findById(bookID)
				.orElseThrow(() -> new ResourceNotFoundException("Book not found with ID: " + bookID));
		BookDTO dto = new BookDTO(book.getBookID(), book.getTitle(), book.getAuthor(), book.isAvailable(),
				book.getCheckedOutByUser() != null ? book.getCheckedOutByUser().getUserID() : null);
		return dto;
	}

}
