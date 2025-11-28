package ua.edu.nuos.restdemo.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@NoArgsConstructor
@Table(name = "academ_group")
public class Group {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @Column(name = "name", nullable = false, length = 10)
    private String name;

    @Column(name = "major", nullable = false, length = 4)
    private String major;

    @OneToMany(mappedBy = "group", orphanRemoval = true)
    private List<Student> students = new ArrayList<>();

    public Group(String name, String major) {
        this.name = name;
        this.major = major;
    }

    @Override
    public String toString() {
        return String.format("%s %s", major, name);
    }


}