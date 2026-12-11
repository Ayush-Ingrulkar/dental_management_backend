package com.example.dental_management.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.dental_management.dto.DoctorDTO;
import com.example.dental_management.entity.Doctor;
import com.example.dental_management.exception.ResourceNotFoundException;
import com.example.dental_management.repository.DoctorRepository;

@Service
public class DoctorService {
	private final DoctorRepository doctorRepository;
	
	public DoctorService(DoctorRepository doctorRepository) {
		this.doctorRepository = doctorRepository;
	}
	
	public DoctorDTO saveDoctor(DoctorDTO doctorDTO) {

	    Doctor doctor = new Doctor();

	    doctor.setName(doctorDTO.getName());
	    doctor.setSpecialization(doctorDTO.getSpecialization());
	    doctor.setQualification(doctorDTO.getQualification());
	    doctor.setExperience(doctorDTO.getExperience());

	    Doctor savedDoctor = doctorRepository.save(doctor);

	    return DoctorDTO.fromEntity(savedDoctor);
	}
	
	public List<DoctorDTO> getAllDoctors(){
		return doctorRepository.findAll().stream().map(DoctorDTO::fromEntity).toList();
	}
	
	public DoctorDTO getDoctorById(Integer id) {
		Doctor doctor =  doctorRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Doctor not found with ID: " + id));
		return DoctorDTO.fromEntity(doctor);
	}
	
	public void deleteDoctor(Integer id) {
		doctorRepository.deleteById(id);
	}
}
