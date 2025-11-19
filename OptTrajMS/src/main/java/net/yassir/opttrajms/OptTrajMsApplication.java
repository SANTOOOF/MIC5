package net.yassir.opttrajms;

import net.yassir.opttrajms.model.Bus;
import net.yassir.opttrajms.model.Route;
import net.yassir.opttrajms.model.Student;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.beans.factory.annotation.Qualifier;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@SpringBootApplication
public class OptTrajMsApplication {

    public static void main(String[] args) {
        SpringApplication.run(OptTrajMsApplication.class, args);
    }

    @Bean
    public List<Student> initializeStudents() {
        List<Student> students = new ArrayList<>();
        students.add(new Student(1L, "Mohamed", 33.8935, -5.5473)); // Meknes Center
        students.add(new Student(2L, "Yassine", 33.8950, -5.5400)); // Near Bab Mansour
        students.add(new Student(3L, "Fatima", 33.9000, -5.5600));  // Near Marjane
        students.add(new Student(4L, "Ahmed", 33.8850, -5.5300));   // Hamria
        students.add(new Student(5L, "Sara", 33.8800, -5.5500));    // Near Medina

        return students;
    }

    @Bean
    public List<Bus> initializeBuses() {
        List<Bus> buses = new ArrayList<>();
        buses.add(new Bus(101L, "AB-123-CD", 30, "Driver A"));
        buses.add(new Bus(102L, "EF-456-GH", 25, "Driver B"));
        return buses;
    }

    @Bean(name = "morningCircuits")
    public Map<Long, List<Long>> initializeMorningCircuits() {
        Map<Long, List<Long>> morningCircuits = new ConcurrentHashMap<>();
        morningCircuits.put(101L, Arrays.asList(1L, 3L)); // Bus 101 picks up Student 1 and 3
        morningCircuits.put(102L, Arrays.asList(2L, 4L, 5L)); // Bus 102 picks up Student 2, 4, and 5
        return morningCircuits;
    }

    @Bean(name = "eveningCircuits")
    public Map<Long, List<Long>> initializeEveningCircuits() {
        Map<Long, List<Long>> eveningCircuits = new ConcurrentHashMap<>();
        eveningCircuits.put(101L, Arrays.asList(1L, 3L)); // Bus 101 drops off Student 1 and 3
        eveningCircuits.put(102L, Arrays.asList(2L, 4L, 5L)); // Bus 102 drops off Student 2, 4, and 5
        return eveningCircuits;
    }

    @Bean
    public Map<Long, Route> initializeRoutes() {
        return new ConcurrentHashMap<>(); // Routes will be generated dynamically
    }
}


