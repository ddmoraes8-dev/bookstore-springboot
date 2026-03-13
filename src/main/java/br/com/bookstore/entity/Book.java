package br.com.bookstore.entity;

import br.com.bookstore.domain.BookCategory;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name = "books", uniqueConstraints = {
        @UniqueConstraint(name = "uk_books_isbn", columnNames = "isbn")
})
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, length = 32)
    private String isbn;

    @Column(name = "date_created", nullable = false)
    private OffsetDateTime dateCreated;

    @Column(name = "publication_house", nullable = false)
    private String publicationHouse;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private BookCategory category;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal price;

    @Column(nullable = false)
    private Integer stock;

    public Book() {
    }

    public Book(Long id, String name, String isbn, OffsetDateTime dateCreated, String publicationHouse,
                BookCategory category, BigDecimal price, Integer stock) {
        this.id = id;
        this.name = name;
        this.isbn = isbn;
        this.dateCreated = dateCreated;
        this.publicationHouse = publicationHouse;
        this.category = category;
        this.price = price;
        this.stock = stock;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getIsbn() { return isbn; }
    public OffsetDateTime getDateCreated() { return dateCreated; }
    public String getPublicationHouse() { return publicationHouse; }
    public BookCategory getCategory() { return category; }
    public BigDecimal getPrice() { return price; }
    public Integer getStock() { return stock; }

    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public void setDateCreated(OffsetDateTime dateCreated) { this.dateCreated = dateCreated; }
    public void setPublicationHouse(String publicationHouse) { this.publicationHouse = publicationHouse; }
    public void setCategory(BookCategory category) { this.category = category; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public void setStock(Integer stock) { this.stock = stock; }
}
