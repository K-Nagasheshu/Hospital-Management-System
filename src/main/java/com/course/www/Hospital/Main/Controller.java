package com.course.www.Hospital.Main;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.course.www.Hospital.DataBase.HospitalRepository;
import com.course.www.Hospital.DataBase.PatientsRepository;


@RestController
public class Controller {
	
	private UserService service;
	private HospitalRepository hospitalRepository;
	private PatientsRepository patientsRepository;
	
	
	public Controller(UserService service, HospitalRepository hospitalRepository, PatientsRepository patientsRepository) {
		super();
		this.service = service;
		this.hospitalRepository = hospitalRepository;
		this.patientsRepository = patientsRepository;
	}
	
	// get all //
	@GetMapping("/hospitals")
	public List<Hospital> getAll() {
		return hospitalRepository.findAll();
	}
	// Get particular customer and his all orders // 
	 @GetMapping("/hospitals/{hospitalid}")
	public Hospital getHospital(@PathVariable int hospitalid) {
		
		Optional<Hospital> found = hospitalRepository.findById(hospitalid);
		if(found.isEmpty())
			throw new UserNotFoundException("Given Hospital id is not found");
		return found.get();
	}
	// Get particular customer and his particular order // 
	 @GetMapping("/hospitals/{hospitalid}/patients/{patientid}")
	public Patients getPatients(@PathVariable int hospitalid, @PathVariable int patientsid) {
		
		Optional<Hospital> found = hospitalRepository.findById(hospitalid);
		if(found.isEmpty())
			throw new UserNotFoundException("Given Hospital id is not found");
		
		Optional<Patients> foundpatients = patientsRepository.findById(patientsid);
		if(found.isEmpty())
			throw new UserNotFoundException("Given Patient id is not found");
		
		return foundpatients.get();
		
	}
	 
	// insert new Hospital //
	@PostMapping("/hospital")
	public Hospital adding(@RequestBody Hospital newhospital) {
		return hospitalRepository.save(newhospital);
	}
	// Insert new patient for particular existing hospital //  
	@PostMapping("/hospital/{hospitalid}/patients")
	public Patients getdetails(@PathVariable int hospitalid, @RequestBody Patients newpatients) {
		
		Optional<Hospital> found = hospitalRepository.findById(hospitalid);
		if (found.isEmpty())
			throw new UserNotFoundException("Given Hospital id is not found");
		
		newpatients.setHospital(found.get());

		return service.admitpatients(hospitalid, newpatients);
		
	}
	
	 
	
	// update hospital name //
	 @PutMapping("/hospitals/{hospitalid}")
	public Hospital updateHospital(@PathVariable int hospitalid, @RequestBody Hospital newhospital) {
		
		Optional<Hospital> found = hospitalRepository.findById(hospitalid);
		if(found.isEmpty())
			throw new UserNotFoundException("Given Hospital id is not found");
		
		Hospital hai = new Hospital();
		hai.setHospitalName(newhospital.getHospitalName());

		return hospitalRepository.save(hai);
	}
	// update patient name //
	 @PutMapping("/hospitals/{hospitalid}/patients/{patientid}")
	public Patients updatePatients(@PathVariable int hospitalid, @PathVariable int patientid, @RequestBody Patients newpatient) {
		
		Optional<Hospital> found = hospitalRepository.findById(hospitalid);
		if(found.isEmpty())
			throw new UserNotFoundException("Given Hospital id is not found");
		
		Optional<Patients> foundpatients = patientsRepository.findById(patientid);
		if(found.isEmpty())
			throw new UserNotFoundException("Given Patient id is not found");
		
		Patients hello = new Patients();
		hello.setPatientName(newpatient.getPatientName());

		return patientsRepository.save(hello);
	}
	
	// delete all //
	 @DeleteMapping("/hospitals")
	public void deleteAll() {
		hospitalRepository.deleteAll();
	}
	
	// Delete particular customer and his all orders //
	 @DeleteMapping("/hospitals/{hospitalid}")
	public void deleteHospital(@PathVariable int hospitalid) {
		
		Optional<Hospital> found = hospitalRepository.findById(hospitalid);
		if(found.isEmpty())
			throw new UserNotFoundException("Given Hospital id is not found");
		
		hospitalRepository.deleteById(hospitalid);
	}
	// Delete particular customer particular orders //
	 @DeleteMapping("/hospitals/{hospitalid}/patients/{patientid}")
	public void deletePatient(@PathVariable int hospitalid, @PathVariable int patientsid) {
		
		Optional<Hospital> found = hospitalRepository.findById(hospitalid);
		if(found.isEmpty())
			throw new UserNotFoundException("Given Hospital id is not found");
		
		Optional<Patients> foundpatients = patientsRepository.findById(patientsid);
		if(found.isEmpty())
			throw new UserNotFoundException("Given Patient id is not found");
		
		patientsRepository.deleteById(patientsid);
	}
	 @GetMapping("/patients/sort/{field}")
	public List<Patients> sorting(@PathVariable String feild) {
		return service.sorting(feild);
	}
	 @GetMapping("/patients/page/{pageoff}/{pagesize}")
	public Page<Patients> pagination(@PathVariable int pageoff, @PathVariable int Pagesize) {
		return service.pagination(pageoff, Pagesize);
	}
	 
}

