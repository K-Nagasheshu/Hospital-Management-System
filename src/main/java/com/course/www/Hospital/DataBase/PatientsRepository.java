package com.course.www.Hospital.DataBase;

import org.springframework.data.jpa.repository.JpaRepository;

import com.course.www.Hospital.Main.Patients;


public interface PatientsRepository extends JpaRepository<Patients, Integer>{

}
