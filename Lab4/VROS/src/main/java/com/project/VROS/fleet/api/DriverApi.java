package com.project.VROS.fleet.api;

public interface DriverApi {

    boolean driverExistsByEmail(String email);

    void registerDriver(DriverRegistrationData data);
}
