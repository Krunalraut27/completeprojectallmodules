package com.gtt.service;

import com.gtt.config.SparkConfig;
import com.gtt.entity.Patients;
import com.gtt.repository.PatientRepository;
import org.apache.spark.sql.Dataset;
import org.apache.spark.sql.Row;
import org.apache.spark.sql.SparkSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientServices {

    @Autowired
    private PatientRepository patientRepository;

    

//    @Autowired
    private SparkSession sparkSession;

    public PatientServices(SparkSession sparkSession)
    {
        this.sparkSession=sparkSession;
    }

    public ResponseEntity<?> savePatient(Patients patient)
    {
        try {
            Patients save = patientRepository.save(patient);
            return ResponseEntity.status(HttpStatus.CREATED).body(save);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Something Went Wrong");
        }
    }

    public ResponseEntity<?> getAllPatient()
    {
        try {
            List<Patients> allPatient = patientRepository.findAll();

            Dataset<Row> dataFrame = sparkSession.createDataFrame(allPatient, Patients.class);

//            if(allPatient==null || allPatient.size()<1)
//            {
//                return ResponseEntity.badRequest().body("No record Found");
//            }
//            else
//            {
//                return ResponseEntity.status(200).body(allPatient);
//            }

//             Step 1: Read directly from MySQL
            Dataset<Row> df = sparkSession.read()
                    .format("jdbc")
                    .option("url", "jdbc:mysql://localhost:3306/mydb")
                    .option("dbtable", "patient")
                    .option("user", "root")
                    .option("password", "admin")
                    .option("driver", "com.mysql.cj.jdbc.Driver")
                    .load();

            return ResponseEntity.status(200).body(df);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Something Went Wrong");
        }
    }
}
