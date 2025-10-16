package com.example.curd_basic.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.curd_basic.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}