package com.example.RCK_BackEnd.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.RCK_BackEnd.entity.ContactMessage;

public interface ContactRepository extends JpaRepository<ContactMessage, Long>{
		
	List<ContactMessage> findAllByOrderByCreatedAtDesc();
}
