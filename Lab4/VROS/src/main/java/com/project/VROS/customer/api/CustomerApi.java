
package com.project.VROS.customer.api;
import com.project.VROS.customer.Customer;
import java.util.Optional;

public interface CustomerApi {

    Optional<CustomerData> findCustomerDataById(Long id);

    boolean existsByEmail(String email);

    void registerCustomer(CustomerRegistrationData data);

    Optional<Customer> findCustomerById(Long id);
}


