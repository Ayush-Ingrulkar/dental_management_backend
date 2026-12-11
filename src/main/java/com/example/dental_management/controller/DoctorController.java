package com.example.dental_management.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.dental_management.dto.DoctorDTO;
import com.example.dental_management.entity.Doctor;
import com.example.dental_management.service.DoctorService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/doctors")
public class DoctorController {
	private DoctorService doctorService;
	
	public DoctorController(DoctorService doctorService) {
		this.doctorService = doctorService;
	}
	
	@PostMapping
	public DoctorDTO saveDoctor(@Valid @RequestBody DoctorDTO doctorDTO) {
	    return doctorService.saveDoctor(doctorDTO);
	}
	
	@GetMapping
	public List<DoctorDTO> getAllDoctors(){
		return doctorService.getAllDoctors();
	}
	
	@GetMapping("/{id}")
	public DoctorDTO getDoctorById(@PathVariable Integer id) {
		return doctorService.getDoctorById(id);
	}
	@DeleteMapping("/{id}")
    public void deleteDoctor(@PathVariable Integer id) {
        doctorService.deleteDoctor(id);
    }
}
