package lk.ousl.lab6369.studentmanagement.repository;

import lk.ousl.lab6369.studentmanagement.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
