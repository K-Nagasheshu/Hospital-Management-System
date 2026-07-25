package com.course.www.Hospital.Main;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import com.course.www.Hospital.DataBase.HospitalRepository;
import com.course.www.Hospital.DataBase.PatientsRepository;
import com.course.www.Hospital.Dto.HealthCareDto;


@org.springframework.stereotype.Service
public class UserService {
	
	private HospitalRepository hospitalRepository;
	private PatientsRepository patientsRepository;
	

	public UserService(HospitalRepository hospitalRepository, PatientsRepository patientsRepository) {
		super();
		this.hospitalRepository = hospitalRepository;
		this.patientsRepository = patientsRepository;
	}
	
	public Patients admitpatients(int Hospitalid, Patients newpatients) {
		
		Hospital hospital = hospitalRepository.findById(Hospitalid).get(); {
			
			if (hospital.getHospitalBeds() > 0) {
				hospital.setHospitalBeds(hospital.getHospitalBeds() -1);
				hospitalRepository.save(hospital);
			} else {
				throw new RuntimeException("out of beds");
			}
		}
		return patientsRepository.save(newpatients);
	}
	
	public List<HealthCareDto> getAll() {
		return hospitalRepository.findAll()
				.stream()
				.map(this::convertintoDto)
				.collect(Collectors.toList());
	}
	private HealthCareDto convertintoDto(Hospital hospital) {
		
		HealthCareDto hai = new HealthCareDto();
		
		hai.setHospitalName(hospital.getHospitalName());
		hai.setHospitalRegNo(hospital.getHospitalRegNo());
		
		Patients patient = hospital.getPatients().get(0);
		patient.setPatientId(patient.getPatientId());
		patient.setPatientName(patient.getPatientName());
		
		return hai;
	}
	
	public List<Patients> sorting(String feild) {
		return patientsRepository.findAll(Sort.by(Sort.Direction.ASC,feild));
	}
	public Page<Patients> pagination(int pageoff, int pagesize) {
		return patientsRepository.findAll(PageRequest.of(pageoff, pagesize));
	}
}

