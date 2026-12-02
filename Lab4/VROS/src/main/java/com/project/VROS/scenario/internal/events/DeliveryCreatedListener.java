
package com.project.VROS.scenario.internal.events;

import com.project.VROS.delivery.api.DeliveryCreated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;

@Component
public class DeliveryCreatedListener {

    private static final Logger log =
            LoggerFactory.getLogger(DeliveryCreatedListener.class);

    @ApplicationModuleListener
    public void on(DeliveryCreated event) {
        log.info(
                "New delivery available for scenarios: id={}, customerId={}, quantity={}",
                event.deliveryId(),
                event.customerId(),
                event.quantity()
        );
    }
}
