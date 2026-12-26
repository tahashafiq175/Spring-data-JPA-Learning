package com.SpringJpaOne.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.catalina.User;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "addresses")
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer addressId;
    @Column(length = 50)
    private String street;
    @Column(length = 10,nullable = false)
    private String city;
    @Column(length = 10,nullable = false,unique = true)
    private String state;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id")
//    @JsonIgnore
    @JsonBackReference
    private Student student;
}
