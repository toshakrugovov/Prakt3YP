package com.example.project2.converter;

import com.example.project2.model.Customer;
import com.example.project2.repository.CustomerRepository;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class StringToCustomerConverter implements Converter<String, Customer> {

    private final CustomerRepository customerRepository;

    public StringToCustomerConverter(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public Customer convert(String source) {
        if (source == null || source.trim().isEmpty()) {
            return null;
        }
        Long id = Long.valueOf(source);
        return customerRepository.findById(id).orElse(null);
    }
}
