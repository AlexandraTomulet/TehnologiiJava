package com.project.VROS.identity.internal;

import com.project.VROS.customer.api.CustomerApi;
import com.project.VROS.customer.api.CustomerRegistrationData;
import com.project.VROS.fleet.api.DriverApi;
import com.project.VROS.fleet.api.DriverRegistrationData;
import com.project.VROS.identity.Role;
import com.project.VROS.identity.User;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RegistrationService {

    private final UserRepository userRepository;
    private final CustomerApi customerApi;
    private final DriverApi driverApi;
    private final PasswordEncoder passwordEncoder;

    public RegistrationService(
            UserRepository userRepository,
            CustomerApi customerApi,
            DriverApi driverApi,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.customerApi = customerApi;
        this.driverApi = driverApi;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public RegisterResponse register(RegisterRequest request) {

        if (userRepository.findByEmail(request.email()).isPresent()
                || customerApi.existsByEmail(request.email())
                || driverApi.driverExistsByEmail(request.email())) {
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

        if (request.role() == Role.CUSTOMER) {
            if (request.address() == null || request.address().isBlank()
                    || request.coordinates() == null
                    || request.coordinates().isBlank()) {
                throw new IllegalArgumentException(
                        "Address and coordinates are required for customers"
                );
            }
        }

        User user = new User(
                request.email(),
                passwordEncoder.encode(request.password()),
                request.role()
        );

        userRepository.save(user);

        if (request.role() == Role.CUSTOMER) {
            customerApi.registerCustomer(
                    new CustomerRegistrationData(
                            request.name(),
                            request.email(),
                            request.phone(),
                            request.address(),
                            request.coordinates(),
                            user.getId()
                    )
            );
        } else {
            driverApi.registerDriver(
                    new DriverRegistrationData(
                            request.name(),
                            request.email(),
                            request.phone(),
                            user.getId()
                    )
            );
        }

        return new RegisterResponse(
                user.getId(),
                user.getEmail(),
                user.getRole(),
                "Registration successful"
        );
    }
}