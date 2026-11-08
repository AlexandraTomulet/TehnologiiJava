package com.project.VROS.service;

import com.project.VROS.dto.RegisterRequest;
import com.project.VROS.dto.RegisterResponse;
import com.project.VROS.entity.*;
import com.project.VROS.repository.*;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RegistrationService {

    private final UserRepository userRepository;
    private final CustomerRepository customerRepository;
    private final DriverRepository driverRepository;
    private final PasswordEncoder passwordEncoder;

    public RegistrationService(
            UserRepository userRepository,
            CustomerRepository customerRepository,
            DriverRepository driverRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.customerRepository = customerRepository;
        this.driverRepository = driverRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public RegisterResponse register(RegisterRequest request) {

        if (userRepository.findByEmail(request.email()).isPresent()
                || customerRepository.existsByEmail(request.email())
                || driverRepository.findByEmail(request.email()).isPresent()) {
            throw new IllegalArgumentException(
                    "Email is already registered"
            );
        }

        if (request.role() != Role.CUSTOMER
                && request.role() != Role.DRIVER) {
            throw new IllegalArgumentException(
                    "Public registration is allowed only for CUSTOMER and DRIVER"
            );
        }

        User user = new User(
                request.email(),
                passwordEncoder.encode(request.password()),
                request.role()
        );

        userRepository.save(user);

        if (request.role() == Role.CUSTOMER) {

            if (request.address() == null || request.address().isBlank()
                    || request.coordinates() == null
                    || request.coordinates().isBlank()) {
                throw new IllegalArgumentException(
                        "Address and coordinates are required for customers"
                );
            }

            Customer customer = new Customer(
                    request.name(),
                    request.email(),
                    request.phone(),
                    request.address(),
                    request.coordinates()
            );

            customer.setUser(user);
            customerRepository.save(customer);

        } else {

            Driver driver = new Driver(
                    request.name(),
                    request.email(),
                    request.phone()
            );

            driver.setUser(user);
            driverRepository.save(driver);
        }

        return new RegisterResponse(
                user.getId(),
                user.getEmail(),
                user.getRole(),
                "Registration successful"
        );
    }
}
