package com.example.dental_management.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.dental_management.entity.DoctorAvailability;
import com.example.dental_management.service.DoctorAvailabilityService;

@RestController
@RequestMapping("api/availability")
public class DoctorAvailabilityController {
	private final DoctorAvailabilityService availabilityService;
	public DoctorAvailabilityController(DoctorAvailabilityService availabilityService ) {
		this.availabilityService = availabilityService;
	}
	
	@PostMapping("/{doctorId}")
	public DoctorAvailability addAvailability(@PathVariable Integer doctorId, @RequestBody DoctorAvailability availability) {
		return availabilityService.saveAvailability(doctorId, availability);
	}
	
	@GetMapping
	public List<DoctorAvailability> getAllAvailability(){
		return availabilityService.getAllAvailability();
	}
	@GetMapping ("/doctor/{doctorId}")
	public List<DoctorAvailability> getAvailabilityByDoctor(@PathVariable Integer doctorId){
		return availabilityService.getAvailabilityByDoctor(doctorId);
	}
	@DeleteMapping("/{availabilityId}")
	public void deleteAvailability(@PathVariable Integer availabilityId) {
		availabilityService.deleteAvailability(availabilityId);
	}
	

}
