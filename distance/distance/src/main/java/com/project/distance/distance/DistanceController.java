
package com.project.distance.distance;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.concurrent.atomic.AtomicInteger;

@RestController
@RequestMapping("/api/distance")
public class DistanceController {

    private final AtomicInteger remainingFailures;
    private final long delayMs;

    public DistanceController(
            @Value("${distance.simulation.fail-first:0}") int failFirst,
            @Value("${distance.simulation.delay-ms:0}") long delayMs) {

        this.remainingFailures = new AtomicInteger(failFirst);
        this.delayMs = delayMs;
    }

    @GetMapping
    public double calculateDistance(
            @RequestParam double lat1,
            @RequestParam double lon1,
            @RequestParam double lat2,
            @RequestParam double lon2) {

        System.out.println("REST request received by DistanceService!");

        // Simulation failure
        if (remainingFailures.getAndUpdate(
                value -> Math.max(0, value - 1)) > 0) {
            System.out.println("Simulated temporary failure!");
            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "Simulated temporary failure");
        }
        // Simulation slow response
        if (delayMs > 0) {
            try {
                System.out.println("Simulating slow response: "
                        + delayMs + " ms");
                Thread.sleep(delayMs);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException(e);
            }
        }

        double earthRadius = 6371.0;

        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);

        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(lat1))
                * Math.cos(Math.toRadians(lat2))
                * Math.sin(dLon / 2) * Math.sin(dLon / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        return earthRadius * c;
    }
}
