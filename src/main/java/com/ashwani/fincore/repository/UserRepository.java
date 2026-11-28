package com.ashwani.fincore.repository;

import com.ashwani.fincore.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

}
