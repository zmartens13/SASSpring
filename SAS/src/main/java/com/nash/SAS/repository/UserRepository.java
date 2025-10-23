package com.nash.SAS.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nash.SAS.domain.User;

/**
 * 
 * @author nash
 *
 */
public interface UserRepository extends JpaRepository<User, Long> {

}
