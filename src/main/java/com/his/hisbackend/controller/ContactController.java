package com.his.hisbackend.controller;

import com.his.hisbackend.model.Contact;
import com.his.hisbackend.service.ContactService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin(origins = "http://localhost:4200")
public class ContactController {
    
    private final ContactService contactService;
    
    public ContactController(ContactService contactService) {
        this.contactService = contactService;
    }
    
    @PostMapping("/public/contact")
    public ResponseEntity<Contact> createMessage(@RequestBody Contact contact) {
        return ResponseEntity.ok(contactService.createMessage(contact));
    }
    
    @GetMapping("/admin/contact")
    public ResponseEntity<List<Contact>> getAllMessages() {
        return ResponseEntity.ok(contactService.getAllMessages());
    }
    
    @GetMapping("/admin/contact/unread")
    public ResponseEntity<List<Contact>> getUnreadMessages() {
        return ResponseEntity.ok(contactService.getUnreadMessages());
    }
    
    @GetMapping("/admin/contact/{id}")
    public ResponseEntity<Contact> getMessageById(@PathVariable Long id) {
        Contact contact = contactService.getMessageById(id);
        return contact != null ? ResponseEntity.ok(contact) : ResponseEntity.notFound().build();
    }
    
    @PutMapping("/admin/contact/{id}/read")
    public ResponseEntity<Contact> markAsRead(@PathVariable Long id) {
        Contact contact = contactService.markAsRead(id);
        return contact != null ? ResponseEntity.ok(contact) : ResponseEntity.notFound().build();
    }
    
    @DeleteMapping("/admin/contact/{id}")
    public ResponseEntity<Void> deleteMessage(@PathVariable Long id) {
        contactService.deleteMessage(id);
        return ResponseEntity.ok().build();
    }
}
