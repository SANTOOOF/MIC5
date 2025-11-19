package net.yassir.opttrajms.controller;

import lombok.RequiredArgsConstructor;
import net.yassir.opttrajms.model.Route;
import net.yassir.opttrajms.service.RouteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/routes")
@RequiredArgsConstructor
public class RouteController {

    private final RouteService routeService;

    // Get optimal route for a bus
    @GetMapping("/{busId}")
    public Route getOptimalRoute(@PathVariable Long busId) {
        return routeService.getOptimalRoute(busId);
    }

    // Calculate ETA for a student
    @GetMapping("/eta/{studentId}")
    public String getETA(@PathVariable Long studentId) {
        return routeService.getEstimatedArrivalTime(studentId);
    }

    // Generate routes (circuitType = Morning/Evening)
    @PostMapping("/generate")
    public List<Route> generateRoutes(@RequestParam String circuitType) {
        return routeService.generateRoutes(circuitType);
    }
}
