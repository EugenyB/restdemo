package ua.edu.nuos.restdemo.dto;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Value;

import java.io.Serializable;

/**
 * DTO for {@link ua.edu.nuos.restdemo.model.Student}
 */
@Value
public class StudentDto implements Serializable {
    Integer id;
    String name;
    Double rating;
}