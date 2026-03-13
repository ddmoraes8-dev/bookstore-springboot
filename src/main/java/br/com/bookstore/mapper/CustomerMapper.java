package br.com.bookstore.mapper;

import br.com.bookstore.dto.customer.CustomerRequest;
import br.com.bookstore.dto.customer.CustomerResponse;
import br.com.bookstore.entity.Customer;
import org.springframework.stereotype.Component;

@Component
public class CustomerMapper {

    public Customer toEntity(CustomerRequest request) {
        Customer customer = new Customer();
        apply(customer, request);
        return customer;
    }

    public void apply(Customer customer, CustomerRequest request) {
        customer.setFirstName(request.firstName());
        customer.setLastName(request.lastName());
        customer.setEmail(request.email());
        customer.setMobilePhone(request.mobilePhone());
        customer.setAddress(request.address());
    }

    public CustomerResponse toResponse(Customer customer) {
        return new CustomerResponse(
                customer.getId(),
                customer.getFirstName(),
                customer.getLastName(),
                customer.getEmail(),
                customer.getMobilePhone(),
                customer.getAddress()
        );
    }
}
