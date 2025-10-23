package com.nash.SAS;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import com.nash.SAS.repository.BookRepository;
import com.nash.SAS.repository.UserRepository;
import com.nash.SAS.service.LibraryService;

@SpringBootTest
@AutoConfigureMockMvc
class LibraryApplicationIntegrationTests {

	@Mock
	private BookRepository bookRepository;

	@Mock
	private UserRepository userRepository;

	@InjectMocks
	private LibraryService libraryService;

	@Autowired
	private MockMvc mockMvc;

	@Test
	void checkoutBook_shouldSucceed_whenBookIsAvailable() throws Exception {
		mockMvc.perform(post("/books/1/checkout/1")).andExpect(status().isOk())
				.andExpect(content().string(org.hamcrest.Matchers.containsString("The Final Empire")));
	}

	@Test
	void checkoutBook_shouldReturnNotFound_whenBookDoesNotExist() throws Exception {
		mockMvc.perform(post("/books/999/checkout/1")).andExpect(status().isNotFound());
	}

	@Test
	void checkoutBook_shouldReturnConflict_whenBookIsAlreadyCheckedOut() throws Exception {
		mockMvc.perform(post("/books/2/checkout/1")).andExpect(status().isOk())
				.andExpect(content().string(org.hamcrest.Matchers.containsString("The Well of Ascension")));
		mockMvc.perform(post("/books/2/checkout/1")).andExpect(status().isConflict()).andExpect(
				content().string(org.hamcrest.Matchers.containsString("This book has already been checked out")));

	}

	@Test
	void returnBook_shouldSucceed_whenBookIsNotAvailable() throws Exception {
		mockMvc.perform(post("/books/3/checkout/1")).andExpect(status().isOk())
				.andExpect(content().string(org.hamcrest.Matchers.containsString("The Hero of Ages")));
		mockMvc.perform(post("/books/3/return")).andExpect(status().isOk())
				.andExpect(content().string(org.hamcrest.Matchers.containsString("available\":true")));
	}

	@Test
	void returnBook_shouldReturnConflict_whenBookIsAvailable() throws Exception {
		mockMvc.perform(post("/books/4/return")).andExpect(status().isConflict())
				.andExpect(content().string(org.hamcrest.Matchers.containsString("Book is already returned.")));
	}

	@Test
	void checkoutBook_shouldReturnNotFound_whenUserDoesNotExist() throws Exception {
		mockMvc.perform(post("/books/4/checkout/999")).andExpect(status().isNotFound())
				.andExpect(content().string(org.hamcrest.Matchers.containsString("User not found:")));
	}

	@Test
	void getUserBooks_shouldSucceed_whenUserDoesExist() throws Exception {
		mockMvc.perform(post("/books/6/checkout/1")).andExpect(status().isOk())
				.andExpect(content().string(org.hamcrest.Matchers.containsString("Oathbringer")));
		mockMvc.perform(get("/users/books/1")).andExpect(status().isOk())
				.andExpect(content().string(org.hamcrest.Matchers.containsString("Oathbringer")));
	}

	@Test
	void getUserBooks_shouldReturnNotFound_whenUserDoesNotExist() throws Exception {
		mockMvc.perform(get("/users/books/999")).andExpect(status().isNotFound())
				.andExpect(content().string(org.hamcrest.Matchers.containsString("User not found")));
	}


	@Test
	void getUser_shouldReturnNotFound_whenUserDoesNotExist() throws Exception {
		mockMvc.perform(get("/users/999")).andExpect(status().isNotFound())
				.andExpect(content().string(org.hamcrest.Matchers.containsString("User not found")));
	}

	@Test
	void getUser_shouldSucceed_whenUserDoesExist() throws Exception {
		mockMvc.perform(get("/users/1")).andExpect(status().isOk())
				.andExpect(content().string(org.hamcrest.Matchers.containsString("Oathbringer")));
	}

	@Test
	void returnBook_shouldSucceed_whenBookHasBeenCheckedOutAndReturned() throws Exception {
		mockMvc.perform(post("/books/3/checkout/1")).andExpect(status().isOk())
				.andExpect(content().string(org.hamcrest.Matchers.containsString("available\":false")));
		mockMvc.perform(post("/books/3/return")).andExpect(status().isOk())
				.andExpect(content().string(org.hamcrest.Matchers.containsString("available\":true")));
		mockMvc.perform(post("/books/3/checkout/1")).andExpect(status().isOk())
				.andExpect(content().string(org.hamcrest.Matchers.containsString("available\":false")));

	}
	
	@Test
	void getBook_shouldReturnNotFound_whenBookDoesNotExist() throws Exception {
		mockMvc.perform(get("/books/999")).andExpect(status().isNotFound())
				.andExpect(content().string(org.hamcrest.Matchers.containsString("Book not found")));
	}

	@Test
	void getBook_shouldSucceed_whenBookDoesExist() throws Exception {
		mockMvc.perform(get("/books/1")).andExpect(status().isOk())
				.andExpect(content().string(org.hamcrest.Matchers.containsString("The Final Empire")));
	}

}
