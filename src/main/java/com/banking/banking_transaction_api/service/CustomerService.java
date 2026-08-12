package com.banking.banking_transaction_api.service;

import com.banking.banking_transaction_api.dto.CustomerRequest;
import com.banking.banking_transaction_api.dto.CustomerResponse;
import com.banking.banking_transaction_api.entity.Customer;
import com.banking.banking_transaction_api.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public CustomerResponse createCustomer(CustomerRequest request) {

        Customer customer = new Customer();

        customer.setFullName(request.getFullName());
        customer.setEmail(request.getEmail());

        Customer savedCustomer = customerRepository.save(customer);

        return new CustomerResponse(
                savedCustomer.getId(),
                savedCustomer.getFullName(),
                savedCustomer.getEmail()
        );
    }

    public CustomerResponse getCustomerById(Long id){

        Customer customer = customerRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Customer not found"));

        return new CustomerResponse(
                customer.getId(),
                customer.getFullName(),
                customer.getEmail()
        );
    }

    public List<CustomerResponse> getAllCustomer(){
        return customerRepository.findAll()
                .stream()
                .map(customer -> new CustomerResponse(
                        customer.getId(),
                        customer.getFullName(),
                        customer.getEmail()
                ))
                .toList();
    }

}