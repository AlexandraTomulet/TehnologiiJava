
package com.project.VROS;

import com.project.VROS.entity.Customer;
import com.project.VROS.repository.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class VrosApplication {

	public static void main(String[] args) {
		SpringApplication.run(VrosApplication.class, args);
	}


	@Bean
	CommandLineRunner testCustomerRepository(CustomerRepository customerRepository) {
		return args -> {
			String email = "maria.popescu@example.com";

			Customer customer = customerRepository.findAll()
					.stream()
					.filter(c -> c.getEmail().equals(email))
					.findFirst()
					.orElseGet(() -> customerRepository.save(
							new Customer(
									"Maria Popescu",
									email,
									"0712345678",
									"Strada Florilor 10",
									"47.1585, 27.6014"
							)
					));

			System.out.println("Customer găsit/salvat: " + customer);

			customerRepository.findById(customer.getId())
					.ifPresent(found ->
							System.out.println("Customer citit: " + found));
		};
	}
}
