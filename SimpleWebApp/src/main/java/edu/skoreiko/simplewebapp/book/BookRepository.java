package edu.skoreiko.simplewebapp.book;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

/**
 * @author Rout
 * @version 1.0.0
 * @project SimpleWebApp
 * @class BookRepository
 * @since 29.09.2025 - 17.24
 */

@Repository
public interface BookRepository extends MongoRepository<Book, String> {
}
