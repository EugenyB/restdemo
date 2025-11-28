package ua.edu.nuos.restdemo.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@NoArgsConstructor
@Table(name = "student")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @Column(name = "name", nullable = false, length = 50)
    private String name;

    @Column(name = "rating")
    private Double rating;

    @ManyToOne
    @JoinColumn(name = "academ_group_id")
    private Group group;


    public Student(String name, Double rating) {
        this.name = name;
        this.rating = rating;
    }

    @Override
    public String toString() {
        return String.format("(%d) %s %6.2f", id, name, rating);
    }
}