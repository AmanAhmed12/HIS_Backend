package com.his.hisbackend.service;

import com.his.hisbackend.model.Contact;
import com.his.hisbackend.repository.ContactRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContactService {
    
    private final ContactRepository contactRepository;
    
    public ContactService(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }
    
    public List<Contact> getAllMessages() {
        return contactRepository.findAllByOrderByCreatedAtDesc();
    }
    
    public List<Contact> getUnreadMessages() {
        return contactRepository.findByIsReadFalseOrderByCreatedAtDesc();
    }
    
    public Contact getMessageById(Long id) {
        return contactRepository.findById(id).orElse(null);
    }
    
    public Contact createMessage(Contact contact) {
        return contactRepository.save(contact);
    }
    
    public Contact markAsRead(Long id) {
        Contact contact = contactRepository.findById(id).orElse(null);
        if (contact != null) {
            contact.setIsRead(true);
            return contactRepository.save(contact);
        }
        return null;
    }
    
    public void deleteMessage(Long id) {
        contactRepository.deleteById(id);
    }
}
