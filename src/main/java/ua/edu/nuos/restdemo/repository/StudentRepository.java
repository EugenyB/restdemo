package ua.edu.nuos.restdemo.repository;

import org.jspecify.annotations.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import ua.edu.nuos.restdemo.model.Student;

public interface StudentRepository extends JpaRepository<@NonNull Student, @NonNull Integer> {
}