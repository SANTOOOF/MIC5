package net.yassir.opttrajms.repository;

import net.yassir.opttrajms.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
