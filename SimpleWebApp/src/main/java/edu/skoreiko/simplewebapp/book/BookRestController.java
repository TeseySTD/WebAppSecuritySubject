package edu.skoreiko.simplewebapp.book;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author Rout
 * @version 1.0.0
 * @project SimpleWebApp
 * @class BookController
 * @since 29.09.2025 - 17.28
 */

@RestController
@RequestMapping("/api/v1/books")
@AllArgsConstructor
public class BookRestController {

    private final BookService service;

    @GetMapping
    public List<Book> getBooks() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Book getOne(@PathVariable String id) {
        return service.getById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteOne(@PathVariable String id) {
        service.deleteById(id);
    }

    @PostMapping
    public Book createBook(@RequestBody Book book) {
        return service.createBook(book);
    }

    @PutMapping
    public Book updateBook(@RequestBody Book book) {
        return service.updateBook(book);
    }

    @GetMapping("/lib/user")
    public String libUser() {
        return "Hello from books library to User!";
    }

    @GetMapping("lib/admin")
    public String libAdmin() {
        return "Hello from books library to Admin!";
    }

    @GetMapping("lib/superadmin")
    public String libSuperadmin(){return "Hello from books library to Superadmin!";}

    @GetMapping("lib/unknown")
    public String libUnknown() {
        return "Hello from books library to Unknown!";
    }
}
