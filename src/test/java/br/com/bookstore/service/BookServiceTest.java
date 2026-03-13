package br.com.bookstore.service;

import br.com.bookstore.domain.BookCategory;

import br.com.bookstore.dto.book.BookRequest;
import br.com.bookstore.exception.BusinessException;
import br.com.bookstore.mapper.BookMapper;
import br.com.bookstore.repository.BookRepository;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class BookServiceTest {

    private final BookRepository bookRepository = mock(BookRepository.class);
    private final BookService bookService = new BookService(bookRepository, new BookMapper());

    @Test
    void shouldRejectDuplicatedIsbn() {
        when(bookRepository.existsByIsbn("123")).thenReturn(true);

        BookRequest request = new BookRequest("Test", "123", "Pub", BookCategory.TECHNOLOGY,
                BigDecimal.TEN, 2);

        assertThrows(BusinessException.class, () -> bookService.create(request));
        verify(bookRepository, never()).save(any());
    }
}
