package com.gtt.controller;

import com.gtt.entity.Patients;
import com.gtt.service.PatientServices;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@RestController
public class PatientController {

    @Autowired
    private PatientServices patientServices;

    @PostMapping("/savePatient")
    @PreAuthorize("hasAuthority('Admin')")
    public ResponseEntity savePatient(@Valid @RequestBody Patients patient, BindingResult result)
    {
        patient.setCreatedDate(LocalDate.now());
        patient.setModifiedDate(LocalDate.now());
        patient.setStatus(1);
        return patientServices.savePatient(patient);
    }


    @GetMapping("/getAllPatient")
    @PreAuthorize("hasAuthority('Admin')")
    public ResponseEntity getAllPatient()
    {
        return patientServices.getAllPatient();
    }
}
