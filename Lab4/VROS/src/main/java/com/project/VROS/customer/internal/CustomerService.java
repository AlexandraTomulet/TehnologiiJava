
package com.project.VROS.customer.internal;

import com.project.VROS.customer.Customer;
import com.project.VROS.customer.api.CustomerApi;
import com.project.VROS.customer.api.CustomerData;
import com.project.VROS.customer.api.CustomerRegistrationData;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService implements CustomerApi {

    private final CustomerRepository repository;

    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
    }

    public Customer save(Customer customer) {
        return repository.save(customer);
    }

    public Optional<Customer> findById(Long id) {
        return repository.findById(id);
    }

    public List<Customer> findAll() {
        return repository.findAll();
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    @Override
    public Optional<CustomerData> findCustomerDataById(Long id) {
        return repository.findById(id)
                .map(customer -> new CustomerData(
                        customer.getId(),
                        customer.getName(),
                        customer.getEmail(),
                        customer.getPhone(),
                        customer.getAddress(),
                        customer.getCoordinates()
                ));
    }

    @Override
    public boolean existsByEmail(String email) {
        return repository.existsByEmail(email);
    }

    @Override
    public void registerCustomer(CustomerRegistrationData data) {
        Customer customer = new Customer(
                data.name(),
                data.email(),
                data.phone(),
                data.address(),
                data.coordinates()
        );

        customer.setUserId(data.userId());
        repository.save(customer);
    }

    @Override
    public Optional<Customer> findCustomerById(Long id) {
        return repository.findById(id);
    }
}
