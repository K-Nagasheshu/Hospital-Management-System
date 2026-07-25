package com.course.www.Hospital.DataBase;

import org.springframework.data.jpa.repository.JpaRepository;

import com.course.www.Hospital.Main.Hospital;


public interface HospitalRepository extends JpaRepository<Hospital, Integer>{

}
