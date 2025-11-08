package edu.skoreiko.simplewebapp.book;

import jakarta.annotation.security.PermitAll;
import lombok.AllArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static edu.skoreiko.simplewebapp.book.BookRestController.basePath;

/**
 * @author Rout
 * @version 1.0.0
 * @project SimpleWebApp
 * @class BookController
 * @since 29.09.2025 - 17.28
 */

@RestController
@RequestMapping(basePath)
@AllArgsConstructor
public class BookRestController {
    public static final String basePath = "/api/v1/books";

    private final BookService service;

    @PreAuthorize("hasAnyRole('USER', 'ADMIN', 'SUPERADMIN')")
    @GetMapping
    public List<Book> getBooks() {
        return service.getAll();
    }

    @PreAuthorize("hasAnyRole('USER', 'ADMIN', 'SUPERADMIN')")
    @GetMapping("/{id}")
    public Book getOne(@PathVariable String id) {
        return service.getById(id);
    }

    @PreAuthorize("hasAnyRole('SUPERADMIN')")
    @DeleteMapping("/{id}")
    public void deleteOne(@PathVariable String id) {
        service.deleteById(id);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'SUPERADMIN')")
    @PostMapping
    public Book createBook(@RequestBody Book book) {
        return service.createBook(book);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'SUPERADMIN')")
    @PutMapping
    public Book updateBook(@RequestBody Book book) {
        return service.updateBook(book);
    }

    @PreAuthorize("hasAnyRole('USER')")
    @GetMapping("/lib/user")
    public String libUser() {
        return "Hello from books library to User!";
    }

    @PreAuthorize("hasAnyRole('ADMIN')")
    @GetMapping("lib/admin")
    public String libAdmin() {
        return "Hello from books library to Admin!";
    }

    @PreAuthorize("hasAnyRole('SUPERADMIN')")
    @GetMapping("lib/superadmin")
    public String libSuperadmin(){return "Hello from books library to Superadmin!";}

    @PermitAll
    @GetMapping("lib/unknown")
    public String libUnknown() {
        return "Hello from books library to Unknown!";
    }
}
