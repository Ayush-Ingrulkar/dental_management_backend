package com.example.dental_management.dto;

import com.example.dental_management.entity.Patient;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class PatientDTO {
	private Integer patientId;
	@NotBlank(message = "Patient name is required")
	private String name;
	@NotBlank(message = "Patient Email is required")
	@Email(message = "Enter a valid email address")
	private String email;
	@NotBlank(message = "Phone number is required")
	@Pattern(regexp = "^[0-9]{10}$",
	         message = "Phone number must contain exactly 10 digits")
	private String phone;
	public PatientDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	public PatientDTO(Integer patientId, String name, String email, String phone) {
		super();
		this.patientId = patientId;
		this.name = name;
		this.email = email;
		this.phone = phone;
	}
	public Integer getPatientId() {
		return patientId;
	}
	public void setPatientId(Integer patientId) {
		this.patientId = patientId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	
	public static PatientDTO fromEntity(Patient patient) {
		return new PatientDTO(
				patient.getPatient_Id(),
				patient.getName(),
				patient.getEmail(),
				patient.getPhone());
	}
	
}
