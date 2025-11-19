package net.yassir.opttrajms.service.impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import net.yassir.opttrajms.model.Bus;
import net.yassir.opttrajms.model.Route;
import net.yassir.opttrajms.model.Student;
import net.yassir.opttrajms.repository.BusRepository;
import net.yassir.opttrajms.repository.RouteRepository;
import net.yassir.opttrajms.repository.StudentRepository;
import net.yassir.opttrajms.service.RouteService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class RouteServiceImpl implements RouteService {

    private final RouteRepository routeRepository;
    private final BusRepository busRepository;
    private final StudentRepository studentRepository;

    private final WebClient webClient;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public RouteServiceImpl(RouteRepository routeRepository,
                            BusRepository busRepository,
                            StudentRepository studentRepository,
                            @Value("${osrm.base.url}") String osrmBaseUrl) {
        this.routeRepository = routeRepository;
        this.busRepository = busRepository;
        this.studentRepository = studentRepository;
        this.webClient = WebClient.builder().baseUrl(osrmBaseUrl).build();
    }

    @Override
    public Route getOptimalRoute(Long busId) {
        return routeRepository.findAll().stream()
                .filter(r -> r.getBus().getId().equals(busId))
                .findFirst()
                .orElse(null);
    }

    @Override
    public String getEstimatedArrivalTime(Long studentId) {
        Optional<Student> studentOpt = studentRepository.findById(studentId);
        if (studentOpt.isEmpty()) return "Student not found";

        Student student = studentOpt.get();

        try {
            String origin = "-5.5473,33.8935"; // School location (Lon,Lat)
            String destination = String.format(Locale.US, "%.4f,%.4f", student.getLongitude(), student.getLatitude());

            String response = webClient.get()
                    .uri("/table/v1/driving/{coordinates}?annotations=duration", origin + ";" + destination)
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();

            JsonNode rootNode = objectMapper.readTree(response);
            if (rootNode.has("durations") && rootNode.get("durations").isArray()) {
                JsonNode durations = rootNode.get("durations");
                if (durations.size() > 0 && durations.get(0).isArray() && durations.get(0).size() > 1) {
                    double durationSeconds = durations.get(0).get(1).asDouble();
                    long minutes = (long) (durationSeconds / 60);
                    long seconds = (long) (durationSeconds % 60);
                    return String.format("%d minutes %d seconds", minutes, seconds);
                }
            }
        } catch (Exception e) {
            return "Error calculating ETA: " + e.getMessage();
        }
        return "ETA not available";
    }

    @Override
    public List<Route> generateRoutes(String circuitType) {
        List<Route> newRoutes = new ArrayList<>();
        List<Bus> buses = busRepository.findAll();
        List<Student> students = studentRepository.findAll();

        for (Bus bus : buses) {
            List<Long> studentIds = students.stream()
                    .map(Student::getId)
                    .collect(Collectors.toList());

            try {
                String origin = "-5.5473,33.8935"; // School coordinates
                StringBuilder waypoints = new StringBuilder();
                for (Long id : studentIds) {
                    Student s = studentRepository.findById(id).orElse(null);
                    if (s != null)
                        waypoints.append(String.format(Locale.US, ";%.4f,%.4f", s.getLongitude(), s.getLatitude()));
                }

                String coordinates = origin + waypoints;

                String response = webClient.get()
                        .uri("/route/v1/driving/{coordinates}?overview=full&geometries=polyline", coordinates)
                        .retrieve()
                        .bodyToMono(String.class)
                        .block();

                JsonNode rootNode = objectMapper.readTree(response);
                if (rootNode.has("routes") && rootNode.get("routes").isArray() && rootNode.get("routes").size() > 0) {
                    JsonNode routeNode = rootNode.get("routes").get(0);
                    if (routeNode.has("geometry")) {
                        String encodedPolyline = routeNode.get("geometry").asText();

                        Route route = new Route();
                        route.setBus(bus);
                        route.setStudentIds(studentIds);
                        route.setRouteName(circuitType + "-" + bus.getId());
                        route.setPolyline(encodedPolyline);

                        newRoutes.add(route);
                        routeRepository.save(route);
                    }
                }
            } catch (Exception e) {
                System.err.println("Error generating route for bus " + bus.getId() + ": " + e.getMessage());
            }
        }

        return newRoutes;
    }
}
