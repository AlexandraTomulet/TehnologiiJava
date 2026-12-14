package com.project.optimizationworker.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import java.time.Duration;

@Component
public class DistanceClient {

    private final RestClient restClient;
    private final int maxRetries;
    private final long retryDelay;

    public DistanceClient(
            @Value("${distance.service.url}") String serviceUrl,
            @Value("${distance.retry.max-attempts:3}") int maxRetries,
            @Value("${distance.retry.delay:500}") long retryDelay,
            @Value("${distance.timeout:2000}") long timeout) {

        SimpleClientHttpRequestFactory factory =
                new SimpleClientHttpRequestFactory();

        factory.setConnectTimeout(Duration.ofMillis(timeout));
        factory.setReadTimeout(Duration.ofMillis(timeout));

        this.restClient = RestClient.builder()
                .baseUrl(serviceUrl)
                .requestFactory(factory)
                .build();

        this.maxRetries = maxRetries;
        this.retryDelay = retryDelay;
    }

    public double calculateDistance(
            double lat1, double lon1,
            double lat2, double lon2) {

        for (int attempt = 1; attempt <= maxRetries; attempt++) {
            try {
                return restClient.get()
                        .uri(uriBuilder -> uriBuilder
                                .path("/api/distance")
                                .queryParam("lat1", lat1)
                                .queryParam("lon1", lon1)
                                .queryParam("lat2", lat2)
                                .queryParam("lon2", lon2)
                                .build())
                        .retrieve()
                        .body(Double.class);

            } catch (Exception e) {
                System.err.println("DistanceService call failed. Attempt "
                        + attempt + "/" + maxRetries);
                System.err.println("Reason: " + e.getMessage());

                if (attempt == maxRetries) {
                    System.out.println(
                            "DistanceService unavailable. Using fallback.");
                    return haversineFallback(lat1, lon1, lat2, lon2);
                }

                try {
                    Thread.sleep(retryDelay);
                } catch (InterruptedException interrupted) {
                    Thread.currentThread().interrupt();
                    return haversineFallback(lat1, lon1, lat2, lon2);
                }
            }
        }

        return haversineFallback(lat1, lon1, lat2, lon2);
    }

    private double haversineFallback(
            double lat1, double lon1,
            double lat2, double lon2) {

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
