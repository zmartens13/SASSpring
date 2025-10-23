package com.nash.SAS.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.nash.SAS.domain.Book;

public interface BookRepository extends JpaRepository<Book, Long> {
	
}
