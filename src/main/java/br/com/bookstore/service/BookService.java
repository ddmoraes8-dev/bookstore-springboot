package br.com.bookstore.service;

import br.com.bookstore.dto.book.BookRequest;
import br.com.bookstore.dto.book.BookResponse;
import br.com.bookstore.entity.Book;
import br.com.bookstore.exception.BusinessException;
import br.com.bookstore.exception.NotFoundException;
import br.com.bookstore.mapper.BookMapper;
import br.com.bookstore.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final BookMapper bookMapper;

    public BookService(BookRepository bookRepository, BookMapper bookMapper) {
        this.bookRepository = bookRepository;
        this.bookMapper = bookMapper;
    }

    @Transactional
    public BookResponse create(BookRequest request) {
        validateIsbn(request.isbn(), null);
        Book book = bookMapper.toEntity(request);
        return bookMapper.toResponse(bookRepository.save(book));
    }

    @Transactional(readOnly = true)
    public List<BookResponse> findAll() {
        return bookRepository.findAll().stream().map(bookMapper::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public BookResponse findById(Long id) {
        return bookMapper.toResponse(getEntity(id));
    }

    @Transactional
    public BookResponse update(Long id, BookRequest request) {
        validateIsbn(request.isbn(), id);
        Book book = getEntity(id);
        bookMapper.apply(book, request);
        return bookMapper.toResponse(bookRepository.save(book));
    }

    @Transactional
    public void delete(Long id) {
        Book book = getEntity(id);
        bookRepository.delete(book);
    }

    public Book getEntity(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Book not found: " + id));
    }

    private void validateIsbn(String isbn, Long currentId) {
        boolean exists = currentId == null
                ? bookRepository.existsByIsbn(isbn)
                : bookRepository.existsByIsbnAndIdNot(isbn, currentId);

        if (exists) {
            throw new BusinessException("ISBN already exists: " + isbn);
        }
    }
}
