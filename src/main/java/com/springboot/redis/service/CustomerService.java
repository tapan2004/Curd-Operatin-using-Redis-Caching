package com.springboot.redis.service;

import com.springboot.redis.entiy.Customer;
import com.springboot.redis.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CustomerService {
    private final CustomerRepository customerRepository;

    public Customer addCustomer(Customer customer){
        return customerRepository.save(customer);
    }

    public List<Customer> getAllCustomer(){
        List<Customer> allCustomer = new ArrayList<>();
        customerRepository.findAll().forEach(allCustomer::add);
        return allCustomer;
    }

    public Customer getCustomerById(int id){
        Optional<Customer> optionalCustomer
                = customerRepository.findById(String.valueOf(id));
        return optionalCustomer.orElse(null);
    }

    public Customer updateCustomerById(int id,
                                       Customer newCustomer){
        Optional<Customer> existingCustomer
                = customerRepository.findById(String.valueOf(id));

        if (existingCustomer.isPresent()) {
            Customer updatedCustomer
                    = existingCustomer.get();

            updatedCustomer.setName(newCustomer.getName());
            updatedCustomer.setPhone(newCustomer.getPhone());
            updatedCustomer.setEmail(newCustomer.getEmail());

           customerRepository.deleteById(String.valueOf(id));
            return customerRepository.save(updatedCustomer);
        }
        return null;
    }

    public void deleteCustomerById(int id){
        customerRepository.deleteById(String.valueOf(id));
    }
}
