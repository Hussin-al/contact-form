package dev.contact.controller;

import dev.contact.dto.ContactForm;
import dev.contact.model.ContactMessage;
import dev.contact.service.ContactService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Contact", description = "Kontaktnachrichten")
@RestController
@RequestMapping("/api/contacts")
public class ContactRestController {

    private final ContactService service;

    public ContactRestController(ContactService service) {
        this.service = service;
    }

    @Operation(summary = "Alle Nachrichten abrufen")
    @GetMapping
    public List<ContactMessage> getAll() {
        return service.findAll();
    }

    @Operation(summary = "Neue Nachricht senden")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ContactMessage create(@Valid @RequestBody ContactForm form) {
        return service.save(form);
    }
}
