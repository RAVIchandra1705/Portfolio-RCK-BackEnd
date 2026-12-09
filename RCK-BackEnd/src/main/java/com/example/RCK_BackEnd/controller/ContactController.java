package com.example.RCK_BackEnd.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.RCK_BackEnd.entity.ContactMessage;
import com.example.RCK_BackEnd.repository.ContactRepository;

@RestController
@RequestMapping("/api/contact")
public class ContactController {
	private final ContactRepository contactRepo;
	
	public ContactController(ContactRepository contactRepo) {
		this.contactRepo = contactRepo;
	}
	
	//1. Public visitor submits Contact Form
	@PostMapping
	public ResponseEntity<String> submitContact(@RequestBody ContactMessage contact){
		contact.setStatus("NEW");
		contactRepo.save(contact);
		return ResponseEntity.ok("Message sent Successfully!");
	}
	
	//2. Protected (JWT): Admin fetches all messages for dashboard
	@GetMapping
	public ResponseEntity<List<ContactMessage>> getAllContacts(){
		return ResponseEntity.ok(contactRepo.findAllByOrderByCreatedAtDesc());
	}
	
	//3. PROTECTED (JWT): Admin updates status (NEW / READ / REPLIED)
	@PutMapping("/{id}/status")
	public ResponseEntity<ContactMessage> updateStatus(@PathVariable Long id, @RequestBody Map<String, String> body){
		ContactMessage msg = contactRepo.findById(id)
				.orElseThrow(() -> new RuntimeException("Message not found"));
		msg.setStatus(body.get("status").toUpperCase());
		return ResponseEntity.ok(contactRepo.save(msg));
	}
	
	//4. Protected (JWT): Admin deletes a message
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteContact(@PathVariable Long id){
		contactRepo.deleteById(id);
		return ResponseEntity.ok("Deleted successfully");
	}
}
