package com.gtt.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.apache.logging.log4j.message.Message;

import java.time.LocalDate;

@Entity
@Data
public class Users {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Email(message = "Please Enter Valid Email")
    @NotBlank(message = "Please Enter Email Id")
    @Column(nullable = false)
    private String username;

    private String password;

    private int status;

    @NotBlank(message = "Please enter role")
    private String role;

    private LocalDate createdDate;
    private LocalDate modifiedDate;

}
