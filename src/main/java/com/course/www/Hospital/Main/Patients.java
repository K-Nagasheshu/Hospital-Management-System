package com.course.www.Hospital.Main;


import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Patients {
	
	@Id
	@GeneratedValue
	private Integer patientId;
	
	private String patientName;
	private String patientAddress;
	private String patientDieses;
	
	public Patients() {
		super();
	}
	public Patients(Integer patientId, String patientName, String patientAddress, String patientDieses) {
		super();
		this.patientId = patientId;
		this.patientName = patientName;
		this.patientAddress = patientAddress;
		this.patientDieses = patientDieses;
	}
	@ManyToOne
	@JsonIgnore
	private Hospital hospital;
	public Hospital getHospital() {
		return hospital;
	}
	public void setHospital(Hospital hospital) {
		this.hospital = hospital;
	}
	public Integer getPatientId() {
		return patientId;
	}
	public void setPatientId(Integer patientId) {
		this.patientId = patientId;
	}
	public String getPatientName() {
		return patientName;
	}
	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}
	public String getPatientAddress() {
		return patientAddress;
	}
	public void setPatientAddress(String patientAddress) {
		this.patientAddress = patientAddress;
	}
	public String getPatientDieses() {
		return patientDieses;
	}
	public void setPatientDieses(String patientDieses) {
		this.patientDieses = patientDieses;
	}
	@Override
	public String toString() {
		return "Patients [patientId=" + patientId + ", patientName=" + patientName + ", patientAddress="
				+ patientAddress + ", patientDieses=" + patientDieses + "]";
	}
}