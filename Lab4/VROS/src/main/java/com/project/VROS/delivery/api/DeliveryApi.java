package com.project.VROS.delivery.api;

import com.project.VROS.delivery.Delivery;

import java.util.List;
import java.util.Set;

public interface DeliveryApi {

    List<Delivery> findDeliveriesByIds(Set<Long> ids);
}