package com.course.www.Hospital.Main;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Hospital {

	@Id
	@GeneratedValue
	private Integer hospitalRegNo;
	
	private String hospitalName;
	private String hospitalAddress;
	private Integer hospitalBeds;
	
	public Hospital() {
		super();
	}
	public Hospital(Integer hospitalRegNo, String hospitalName, String hospitalAddress, Integer hospitalBeds) {
		super();
		this.hospitalRegNo = hospitalRegNo;
		this.hospitalName = hospitalName;
		this.hospitalAddress = hospitalAddress;
		this.hospitalBeds = hospitalBeds;
	}
	@OneToMany(mappedBy = "hospital")
	
	public List<Patients> patients;
	public List<Patients> getPatients() {
		return patients;
	}
	public void setPatients(List<Patients> patients) {
		this.patients = patients;
	}
	
	public Integer getHospitalRegNo() {
		return hospitalRegNo;
	}
	public void setHospitalRegNo(Integer hospitalRegNo) {
		this.hospitalRegNo = hospitalRegNo;
	}
	public String getHospitalName() {
		return hospitalName;
	}
	public void setHospitalName(String hospitalName) {
		this.hospitalName = hospitalName;
	}
	public String getHospitalAddress() {
		return hospitalAddress;
	}
	public void setHospitalAddress(String hospitalAddress) {
		this.hospitalAddress = hospitalAddress;
	}
	public Integer getHospitalBeds() {
		return hospitalBeds;
	}
	public void setHospitalBeds(Integer hospitalBeds) {
		this.hospitalBeds = hospitalBeds;
	}
	@Override
	public String toString() {
		return "Hospital [hospitalRegNo=" + hospitalRegNo + ", hospitalName=" + hospitalName + ", hospitalAddress="
				+ hospitalAddress + ", hospitalBeds=" + hospitalBeds + "]";
	}
	
	
}
	
	
	