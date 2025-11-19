# OptTrajMS - School Transport Optimization Microservice

This Spring Boot microservice is responsible for calculating optimal routes, estimating arrival times (ETA) for students, and managing morning and evening bus circuits for a school transport system.

## 1. Project Structure

```
OptTrajMS/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── net/
│   │   │       └── yassir/
│   │   │           └── opttrajms/
│   │   │               └── OptTrajMsApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/
│           └── net/
│               └── yassir/
│                   └── opttrajms/
│                       └── OptTrajMsApplicationTests.java
├── pom.xml
└── README.md
```

## 2. Features

*   **Optimal Route Calculation**: Calculates the most efficient routes for buses based on student locations.
*   **ETA Estimation**: Provides estimated times of arrival for individual students.
*   **Circuit Management**: Manages bus circuits for both morning and evening schedules.
*   **In-Memory Test Data**: Includes in-memory test data for students, buses, and circuit configurations.

## 3. REST APIs

The microservice exposes the following REST endpoints:

*   **GET /routes/optimal**: Returns the optimal route for a given bus based on student locations.
*   **GET /routes/eta/{student_id}**: Returns the estimated time of arrival for a specific student.
*   **POST /routes/generate**: Generates routes for all buses for morning and evening circuits.

## 4. Setup and Running the Project

### 4.1. Prerequisites

*   Java Development Kit (JDK) 17 or higher
*   Maven
*   OSRM (Open Source Routing Machine) instance running on `http://localhost:5000`

### 4.2. OSRM Configuration

Ensure your OSRM instance is running and accessible at `http://localhost:5000`. The application will use this endpoint for routing and ETA calculations. No API key is required for OSRM.


### 4.3. Building and Running

1.  Navigate to the `OptTrajMS` directory:

    ```bash
    cd OptTrajMS
    ```

2.  Build the project using Maven:

    ```bash
    mvn clean install
    ```

3.  Run the Spring Boot application:

    ```bash
    mvn spring-boot:run
    ```

The application will start on `http://localhost:8080` by default.

## 5. In-Memory Test Data

Test data for students, buses, and circuit configurations are initialized in `OptTrajMsApplication.java` using `@Bean` methods. This data is used for demonstration and testing purposes as the microservice does not connect to a persistent database.

## 6. Technologies Used

*   **Spring Boot**: Framework for building the microservice.
*   **Maven**: Dependency management and build automation.
*   **Lombok**: Reduces boilerplate code.
*   **Google Maps Services**: Java client library for Google Maps Platform APIs.
*   **Jackson**: JSON processing.
*   **SLF4J**: Logging facade.

## 7. Error Handling and Logging

Proper error handling and logging mechanisms are implemented to ensure robustness and ease of debugging.

## 8. Performance

The microservice is designed to meet performance requirements, with critical requests aiming for a response time of less than 2 seconds.

## 9. Security

Secure API communication practices are followed to protect data integrity and confidentiality.

## 10. Author

Manus AI


