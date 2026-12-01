package dev.contact.service;

import dev.contact.dto.ContactForm;
import dev.contact.model.ContactMessage;
import dev.contact.repository.ContactRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContactService {

    private final ContactRepository repository;

    public ContactService(ContactRepository repository) {
        this.repository = repository;
    }

    public ContactMessage save(ContactForm form) {
        ContactMessage m = new ContactMessage();
        m.setName(form.getName());
        m.setEmail(form.getEmail());
        m.setSubject(form.getSubject());
        m.setMessage(form.getMessage());
        return repository.save(m);
    }

    public List<ContactMessage> findAll() {
        return repository.findAll(Sort.by(Sort.Direction.DESC, "createdAt"));
    }
}
