package com.example.userManagement.repo;

import com.example.userManagement.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<User, Integer> {

    @Query(value = "SELECT u FROM User u WHERE u.id = ?1")
    User getUserById(Integer id);
}
