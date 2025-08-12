package com.gtt.repository;

import com.gtt.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<Users,Integer> {

    Users findByUsernameAndPassword(String username, String password);

    Users findByUsername(String username);
}
