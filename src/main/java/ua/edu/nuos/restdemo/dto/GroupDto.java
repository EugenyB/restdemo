package ua.edu.nuos.restdemo.dto;

import lombok.Value;

import java.io.Serializable;

/**
 * DTO for {@link ua.edu.nuos.restdemo.model.Group}
 */
@Value
public class GroupDto implements Serializable {
    Integer id;
    String name;
    String major;
}