package com.example.signin.repository;

import org.springframework.stereotype.Repository;

@Repository
public class MessageRepository {
	
	public String getMessage() {
		return "Hello from repository";
	}
}
