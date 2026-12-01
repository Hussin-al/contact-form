package dev.contact.dto;

import jakarta.validation.constraints.*;

public class ContactForm {

    @NotBlank(message = "Name ist erforderlich")
    @Size(max = 100)
    private String name;

    @NotBlank(message = "E-Mail ist erforderlich")
    @Email(message = "Ungültige E-Mail-Adresse")
    @Size(max = 150)
    private String email;

    @NotBlank(message = "Betreff ist erforderlich")
    @Size(max = 150)
    private String subject;

    @NotBlank(message = "Nachricht ist erforderlich")
    @Size(min = 10, max = 2000, message = "Nachricht muss 10–2000 Zeichen lang sein")
    private String message;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
