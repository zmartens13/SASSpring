package com.nash.SAS;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.ArrayList;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.nash.SAS.domain.Book;
import com.nash.SAS.domain.BookDTO;
import com.nash.SAS.domain.User;
import com.nash.SAS.exception.ResourceNotFoundException;
import com.nash.SAS.exception.UnavailableCheckoutException;
import com.nash.SAS.repository.BookRepository;
import com.nash.SAS.repository.UserRepository;
import com.nash.SAS.service.LibraryService;

@ExtendWith(MockitoExtension.class)
class LibraryApplicationUnitTests {

	@InjectMocks
	private LibraryService libraryService;

	@Mock
	private BookRepository bookRepository;

	@Mock
	private UserRepository userRepository;

	private User user;

	private Book book;

	@BeforeEach
	void setUp() {
		user = new User();
		user.setUserID(1L);
		user.setName("Alice");
		user.setCheckedOutBooks(new ArrayList<>());

		book = new Book();
		book.setBookID(1L);
		book.setCheckedOutByUser(null);
		book.setAuthor("Brandon Sanderson");
		book.setTitle("Oathbringer");
		book.setAvailable(true);
	}

	@Test
	void checkoutBook_shouldSucceed_whenBookIsAvailable() throws Exception {
		when(userRepository.findById(1L)).thenReturn(Optional.of(user));
		when(bookRepository.findById(1L)).thenReturn(Optional.of(book));

		libraryService.checkoutBook(1L, 1L);

		assertFalse(book.isAvailable());
		assertEquals(user, book.getCheckedOutByUser());
		assertTrue(user.getCheckedOutBooks().contains(book));
		verify(bookRepository).save(book);
	}

	@Test
	void checkoutBook_shouldReturnNotFound_whenBookDoesNotExist() throws Exception {
		when(bookRepository.findById(1L)).thenReturn(Optional.empty());
		assertThrows(ResourceNotFoundException.class, () -> libraryService.checkoutBook(1L, 1L));
	}

	@Test
	void checkoutBook_shouldReturnUnavailable_whenBookIsAlreadyCheckedOut() throws Exception {
		book.setAvailable(false);
		book.setCheckedOutByUser(user);
		when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
		when(userRepository.findById(1L)).thenReturn(Optional.of(user));

		UnavailableCheckoutException ex = assertThrows(UnavailableCheckoutException.class,
				() -> libraryService.checkoutBook(1L, 1L));

		assertTrue(ex.getMessage().contains("already been checked out"));
	}

	@Test
	void returnBook_shouldSucceed_whenBookIsCheckedOut() throws Exception {
		book.setAvailable(false);
		book.setCheckedOutByUser(user);
		user.getCheckedOutBooks().add(book);
		when(bookRepository.findById(1L)).thenReturn(Optional.of(book));

		libraryService.returnBook(1L);

		assertTrue(book.isAvailable());
		assertNull(book.getCheckedOutByUser());
		verify(bookRepository).save(book);
	}

	@Test
	void returnBook_shouldReturnConflict_whenBookIsAvailable() throws Exception {
		book.setAvailable(true);
		when(bookRepository.findById(1L)).thenReturn(Optional.of(book));

		assertThrows(UnavailableCheckoutException.class, () -> libraryService.returnBook(1L));
	}

	@Test
	void returnBook_shouldReturnIllegalState_whenBookHasNoCheckoutUser() throws Exception {
		book.setAvailable(false);
		when(bookRepository.findById(1L)).thenReturn(Optional.of(book));

		IllegalStateException ex = assertThrows(IllegalStateException.class, () -> {
			libraryService.returnBook(1L);
		});

		assert (ex.getMessage().contains("Checked out book has no borrower"));
	}

	@Test
	void getBook_shouldSucceed_whenBookExists() throws Exception {

		when(bookRepository.findById(1L)).thenReturn(Optional.of(book));

		BookDTO dto = libraryService.getBook(1L);

		assertEquals(1L, dto.getId());
		assertEquals("Oathbringer", dto.getTitle());
		assertEquals("Brandon Sanderson", dto.getAuthor());
	}

	@Test
	void getBook_shouldReturnNotFound_whenBookDoesNotExists() throws Exception {
		when(bookRepository.findById(999L)).thenReturn(Optional.empty());

		assertThrows(ResourceNotFoundException.class, () -> libraryService.getBook(999L));
	}
}
