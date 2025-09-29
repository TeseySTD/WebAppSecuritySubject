package edu.skoreiko.simplewebapp.book;

import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author Rout
 * @version 1.0.0
 * @project SimpleWebApp
 * @class BookService
 * @since 29.09.2025 - 17.24
 */
@Service
@AllArgsConstructor
public class BookService {
    private final BookRepository repository;

    private List<Book> books;

    @PostConstruct
    public void init(){
        books.add(new Book("1", "Title1", "Author1", "Genre"));
        books.add(new Book("2", "Title2", "Author2", "Genre"));
        books.add(new Book("3", "Title3", "Author3", "Genre"));
        books.add(new Book("4", "Title4", "Author4", "Genre"));

        repository.saveAll(books);
    }

    public List<Book> getAll() {
        return repository.findAll();
    }

    public Book getById(String id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteById(String id) {
        repository.deleteById(id);
    }

    public Book createBook(Book book) {
        return repository.save(book);
    }

    public Book updateBook(Book book){
        return repository.save(book);
    }
}
