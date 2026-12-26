package com.SpringJpaOne.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.engine.internal.Cascade;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table (name="jpa_laptops")
public class Laptop {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer laptopId;
    private String laptopName;
    private String brand;
    @OneToOne
    @JoinColumn(name="student_id")
    @JsonBackReference
    private Student student;
}
