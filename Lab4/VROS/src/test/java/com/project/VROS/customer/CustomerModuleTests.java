
package com.project.VROS.customer;

import com.project.VROS.customer.api.CustomerApi;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.modulith.test.ApplicationModuleTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@ApplicationModuleTest
class CustomerModuleTests {

    @Autowired
    private CustomerApi customerApi;

    @Test
    void customerModuleStartsWithPublicApiAvailable() {
        assertNotNull(customerApi);
    }
}
