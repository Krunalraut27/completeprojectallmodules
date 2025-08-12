package com.gtt.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

import java.time.LocalDate;
import java.util.Locale;

@Entity
@Data
public class Patients {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @NotBlank(message = "Please Enter Name")
    @Pattern(regexp = "^[a-zA-Z\\s]+$",
            message = "Name can only contain letters and spaces")
    private String name;
    private int age;
    private String number;
    private LocalDate createdDate;
    private LocalDate modifiedDate;
    private int status;
}
