package br.com.bookstore.repository;

import br.com.bookstore.entity.BookOrder;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface BookOrderRepository extends JpaRepository<BookOrder, Long> {

    @Override
    @EntityGraph(attributePaths = {"customer", "items", "items.book"})
    Optional<BookOrder> findById(Long id);

    @Override
    @EntityGraph(attributePaths = {"customer", "items", "items.book"})
    List<BookOrder> findAll();
}
