package com.course.www.Hospital.Dto;

public class HealthCareDto {
	
	private int hospitalRegNo;
	private String hospitalName;
	private int patientId;
	private String patientName;
	
	public HealthCareDto() {
		super();
	}
	public HealthCareDto(int hospitalRegNo, String hospitalName, int patientId, String patientName) {
		super();
		this.hospitalRegNo = hospitalRegNo;
		this.hospitalName = hospitalName;
		this.patientId = patientId;
		this.patientName = patientName;
	}
	public int getHospitalRegNo() {
		return hospitalRegNo;
	}
	public void setHospitalRegNo(int hospitalRegNo) {
		this.hospitalRegNo = hospitalRegNo;
	}
	public String getHospitalName() {
		return hospitalName;
	}
	public void setHospitalName(String hospitalName) {
		this.hospitalName = hospitalName;
	}
	public int getPatientId() {
		return patientId;
	}
	public void setPatientId(int patientId) {
		this.patientId = patientId;
	}
	public String getPatientName() {
		return patientName;
	}
	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}
	@Override
	public String toString() {
		return "HealthCareDto [hospitalRegNo=" + hospitalRegNo + ", hospitalName=" + hospitalName + ", patientId="
				+ patientId + ", patientName=" + patientName + "]";
	}
}
