package com.project.optimizationworker.client;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import org.junit.jupiter.api.Test;
import org.springframework.web.client.RestClientException;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;

class DistanceClientTest {

    private static final double LAT1 = 47.1585;
    private static final double LON1 = 27.6014;
    private static final double LAT2 = 47.1610;
    private static final double LON2 = 27.6100;

    //Retry
    @Test
    void testRetryAfterTemporaryFailures() throws Exception {
        AtomicInteger requests = new AtomicInteger();
        HttpServer server = startServer(exchange -> {
            int attempt = requests.incrementAndGet();
            if (attempt <= 2) {
                sendResponse(exchange, 503, "");
            } else {
                sendResponse(exchange, 200, "12.5");
            }
        });
        try {
            DistanceClient client = new DistanceClient(
                    serverUrl(server), 3, 10, 1000);
            double result = client.calculateDistance(
                    LAT1, LON1, LAT2, LON2);

            assertEquals(12.5, result, 0.001);
            assertEquals(3, requests.get());

            System.out.println("RETRY TEST PASSED");
        } finally {
            stopServer(server);
        }
    }

    //Timeout
    @Test
    void testTimeout() throws Exception {
        AtomicInteger requests = new AtomicInteger();
        HttpServer server = startServer(exchange -> {
            requests.incrementAndGet();
            try {
                Thread.sleep(500);
                sendResponse(exchange, 200, "12.5");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        try {
            DistanceClient client = new DistanceClient(
                    serverUrl(server), 3, 10, 100);
            double result = client.calculateDistance(
                    LAT1, LON1, LAT2, LON2);
            assertEquals(expectedHaversine(), result, 0.001);
            assertEquals(3, requests.get());
            System.out.println("TIMEOUT TEST PASSED");
        } finally {
            stopServer(server);
        }
    }

    // Fallback
    @Test
    void testFallbackWhenServiceUnavailable() throws Exception {
        int port;
        try (ServerSocket socket = new ServerSocket(0)) {
            port = socket.getLocalPort();
        }
        DistanceClient client = new DistanceClient(
                "http://localhost:" + port, 3, 10, 500);
        double result = client.calculateDistance(
                LAT1, LON1, LAT2, LON2);
        assertEquals(expectedHaversine(), result, 0.001);
        System.out.println("FALLBACK TEST PASSED");
    }

    private HttpServer startServer(
            com.sun.net.httpserver.HttpHandler handler)
            throws IOException {
        HttpServer server = HttpServer.create(
                new InetSocketAddress(0), 0);
        ExecutorService executor =
                Executors.newCachedThreadPool();

        server.setExecutor(executor);
        server.createContext("/api/distance", handler);
        server.start();

        return server;
    }

    private String serverUrl(HttpServer server) {
        return "http://localhost:" + server.getAddress().getPort();
    }

    private void stopServer(HttpServer server) {
        ExecutorService executor =
                (ExecutorService) server.getExecutor();

        server.stop(0);
        executor.shutdownNow();
    }

    private static void sendResponse(
            HttpExchange exchange, int status, String body)
            throws IOException {

        byte[] response = body.getBytes(StandardCharsets.UTF_8);

        exchange.getResponseHeaders().set(
                "Content-Type", "application/json");

        if (body.isEmpty()) {
            exchange.sendResponseHeaders(status, -1);
        } else {
            exchange.sendResponseHeaders(status, response.length);
            exchange.getResponseBody().write(response);
        }

        exchange.close();
    }

    private double expectedHaversine() {
        double earthRadius = 6371.0;

        double dLat = Math.toRadians(LAT2 - LAT1);
        double dLon = Math.toRadians(LON2 - LON1);

        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(LAT1))
                * Math.cos(Math.toRadians(LAT2))
                * Math.sin(dLon / 2) * Math.sin(dLon / 2);

        double c = 2 * Math.atan2(
                Math.sqrt(a), Math.sqrt(1 - a));

        return earthRadius * c;
    }
}
