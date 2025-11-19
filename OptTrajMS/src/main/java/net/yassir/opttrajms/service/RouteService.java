package net.yassir.opttrajms.service;

import net.yassir.opttrajms.model.Route;

import java.util.List;

public interface RouteService {
    Route getOptimalRoute(Long busId);
    String getEstimatedArrivalTime(Long studentId);
    List<Route> generateRoutes(String circuitType);
}


