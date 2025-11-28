package ua.edu.nuos.restdemo.repository;

import org.jspecify.annotations.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import ua.edu.nuos.restdemo.model.Group;

public interface GroupRepository extends JpaRepository<@NonNull Group, @NonNull Integer> {
}