package br.com.bookstore.dto.customer;

public record CustomerResponse(
        Long id,
        String firstName,
        String lastName,
        String email,
        String mobilePhone,
        String address
) {
}
