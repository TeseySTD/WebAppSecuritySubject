package edu.skoreiko.simplewebapp.book;

import lombok.*;
import org.springframework.data.annotation.Id;

/**
 * @author Rout
 * @version 1.0.0
 * @project SimpleWebApp
 * @class Book
 * @since 29.09.2025 - 17.20
 */
@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class Book extends AuditMetaData {
    @Id
    private String id;
    private String title;
    private String author;
    private String genre;

    public Book(String title, String author, String genre) {
        this.title = title;
        this.author = author;
        this.genre = genre;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Book book = (Book) o;

        return id.equals(book.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
