# Contact Form

Kontaktformular mit Spring Boot nach dem MVC-Prinzip. Nachrichten werden in einer Datenbank gespeichert und über Thymeleaf-Seiten sowie eine REST-API verwaltet.

## Features

- Kontaktformular mit serverseitiger Validierung
- Speicherung in H2 (Standard) oder PostgreSQL
- Übersichtsseite aller Nachrichten
- REST-API mit Swagger UI (OpenAPI)
- Responsives Design mit Bootstrap 5

## Tech-Stack

- Java 17, Spring Boot 3.3
- Spring Web MVC, Spring Data JPA, Bean Validation
- Thymeleaf, Bootstrap 5
- H2 / PostgreSQL
- springdoc-openapi (Swagger UI)
- Maven

## Projektstruktur

```
src/main/java/de/example/contact
├── controller   # ContactController (Thymeleaf), ContactRestController (REST)
├── service      # ContactService
├── repository   # ContactRepository
├── model        # ContactMessage (Entity)
└── dto          # ContactForm (Validierung)
src/main/resources
├── templates    # contact.html, messages.html
└── application.properties
```

## Starten

Voraussetzungen: JDK 17 und Maven

```bash
git clone <repo-url>
cd contact-form
mvn spring-boot:run
```

## URLs

| Beschreibung | URL |
|---|---|
| Kontaktformular | http://localhost:8080/ |
| Nachrichten | http://localhost:8080/messages |
| Swagger UI | http://localhost:8080/swagger-ui.html |
| H2-Console | http://localhost:8080/h2-console |

## REST-API

| Methode | Endpoint | Beschreibung |
|---|---|---|
| GET | `/api/contacts` | Alle Nachrichten abrufen |
| POST | `/api/contacts` | Neue Nachricht senden |

Beispiel:

```json
{
  "name": "Max Mustermann",
  "email": "max@example.com",
  "subject": "Hallo",
  "message": "Das ist eine Testnachricht."
}
```

## PostgreSQL verwenden

In `application.properties` die H2-Einstellungen durch diese ersetzen:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/contactdb
spring.datasource.username=postgres
spring.datasource.password=secret
```

