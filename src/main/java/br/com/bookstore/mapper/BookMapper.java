package br.com.bookstore.mapper;

import br.com.bookstore.dto.book.BookRequest;
import br.com.bookstore.dto.book.BookResponse;
import br.com.bookstore.entity.Book;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;

@Component
public class BookMapper {

    public Book toEntity(BookRequest request) {
        Book book = new Book();
        apply(book, request);
        book.setDateCreated(OffsetDateTime.now());
        return book;
    }

    public void apply(Book book, BookRequest request) {
        book.setName(request.name());
        book.setIsbn(request.isbn());
        book.setPublicationHouse(request.publicationHouse());
        book.setCategory(request.category());
        book.setPrice(request.price());
        book.setStock(request.stock());
        if (book.getDateCreated() == null) {
            book.setDateCreated(OffsetDateTime.now());
        }
    }

    public BookResponse toResponse(Book book) {
        return new BookResponse(
                book.getId(),
                book.getName(),
                book.getIsbn(),
                book.getDateCreated(),
                book.getPublicationHouse(),
                book.getCategory(),
                book.getPrice(),
                book.getStock()
        );
    }
}
