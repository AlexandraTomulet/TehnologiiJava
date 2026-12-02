
package com.project.VROS.customer.internal;

import com.project.VROS.customer.Customer;
import com.project.VROS.exception.ResourceNotFoundException;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    private CustomerResponse toResponse(Customer c) {
        return new CustomerResponse(
                c.getId(), c.getName(), c.getEmail(),
                c.getPhone(), c.getAddress(), c.getCoordinates()
        );
    }

    @Operation(summary = "Get all customers",
            description = "Returns all customers with ETag support")
    @GetMapping(produces = {
            "application/json", "application/xml"
    })
    public ResponseEntity<List<CustomerResponse>> getAll(
            @RequestHeader(value = "If-None-Match",
                    required = false) String ifNoneMatch) {

        List<CustomerResponse> customers = service.findAll()
                .stream().map(this::toResponse).toList();

        String etag = "\"" +
                Integer.toHexString(customers.toString().hashCode())
                + "\"";

        if (ifNoneMatch != null &&
                (ifNoneMatch.equals("*") ||
                        Arrays.stream(ifNoneMatch.split(","))
                                .anyMatch(tag -> tag.trim().equals(etag)))) {
            return ResponseEntity.status(HttpStatus.NOT_MODIFIED)
                    .eTag(etag).build();
        }

        return ResponseEntity.ok()
                .eTag(etag)
                .body(customers);
    }

    @GetMapping(value = "/{id}", produces = {
            "application/json", "application/xml"
    })
    public CustomerResponse getById(@PathVariable Long id) {
        return service.findById(id)
                .map(this::toResponse)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Customer not found: " + id));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<CustomerResponse> create(
            @Valid @RequestBody CustomerRequest request) {

        Customer customer = new Customer(
                request.name(), request.email(), request.phone(),
                request.address(), request.coordinates()
        );

        Customer saved = service.save(customer);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(toResponse(saved));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public CustomerResponse update(
            @PathVariable Long id,
            @Valid @RequestBody CustomerRequest request) {

        Customer customer = service.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Customer not found: " + id));

        customer.setName(request.name());
        customer.setEmail(request.email());
        customer.setPhone(request.phone());
        customer.setAddress(request.address());
        customer.setCoordinates(request.coordinates());

        return toResponse(service.save(customer));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (service.findById(id).isEmpty()) {
            throw new ResourceNotFoundException(
                    "Customer not found: " + id);
        }

        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
