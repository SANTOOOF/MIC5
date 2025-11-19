package net.yassir.opttrajms.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Route {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String routeName;

    @ManyToOne
    @JoinColumn(name = "bus_id")
    private Bus bus;

    @ElementCollection
    @CollectionTable(name = "route_students", joinColumns = @JoinColumn(name = "route_id"))
    @Column(name = "student_id")
    private List<Long> studentIds;

    @Lob // Large Object to store long strings
    private String polyline;  // ✅ Add this field
}
