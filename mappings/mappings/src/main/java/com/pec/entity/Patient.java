package com.pec.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long pid;

    private String pname;
    private int page;

    @ManyToMany(cascade = CascadeType.PERSIST)
    @JoinTable(name = "patient_doctor",
            joinColumns = @JoinColumn(name = "pid"),
            inverseJoinColumns = @JoinColumn(name = "did"))
    private List<Doctor> doctors = new ArrayList<>();
}
