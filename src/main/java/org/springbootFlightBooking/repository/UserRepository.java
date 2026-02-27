package org.springbootFlightBooking.repository;

import java.util.Optional;

import org.springbootFlightBooking.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long>{
	
	 Optional<User> findByUsername(String username);
	 
	 
	 
	 

}
