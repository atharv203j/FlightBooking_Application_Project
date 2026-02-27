package org.springbootFlightBooking.Dao;



import java.util.Optional;

import org.springbootFlightBooking.Entity.User;
import org.springbootFlightBooking.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class UserDao {

    @Autowired
    private UserRepository userRepository;

    // Save user
    public User saveUser(User user) {
        return userRepository.save(user);
    }

    // Find by username (used by JWT + Security)
    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    // Find by id
    public Optional<User> findById(Long id) {
        return userRepository.findById(id);
        
    }
}
