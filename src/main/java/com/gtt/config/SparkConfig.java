package com.gtt.config;

import org.apache.spark.SparkConf;
import org.apache.spark.sql.SparkSession;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;

@Configuration
public class SparkConfig {

    @Bean
    @Lazy
    public SparkSession sparkSession() {
        System.setProperty("hadoop.home.dir", "C:\\hadoop");
        System.setProperty("HADOOP_USER_NAME", "krunal");

        SparkSession spark = SparkSession.builder()
                .appName("PatientService")
                .master("local[*]")
                .config("spark.hadoop.hadoop.security.authentication", "simple")
                .getOrCreate();


        return spark;

    }
}
