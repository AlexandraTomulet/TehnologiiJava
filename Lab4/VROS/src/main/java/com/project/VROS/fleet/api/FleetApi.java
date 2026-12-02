package com.project.VROS.fleet.api;

import com.project.VROS.fleet.Vehicle;
import java.util.List;
import java.util.Set;

public interface FleetApi {

    List<Vehicle> findVehiclesByIds(Set<Long> ids);
}