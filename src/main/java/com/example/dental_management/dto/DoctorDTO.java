package com.example.dental_management.dto;

import com.example.dental_management.entity.Doctor;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class DoctorDTO {
	private Integer doctorTd;
	@NotBlank(message= "Doctor Name Should Not be Empty")
	private String name;
	@NotBlank(message= "Specialization Should Not be Empty")
	private String specialization;
	@NotBlank(message= "Qualification Should Not be Empty")
	private String qualification;
	@NotNull(message = "Experience is required")
	@Min(value = 0, message = "Experience cannot be negative")

	private Integer experience;
	public DoctorDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	public DoctorDTO(Integer doctorTd, String name, String specialization, String qualification, Integer experience) {
		super();
		this.doctorTd = doctorTd;
		this.name = name;
		this.specialization = specialization;
		this.qualification = qualification;
		this.experience = experience;
	}
	public Integer getDoctorTd() {
		return doctorTd;
	}
	public void setDoctorTd(Integer doctorTd) {
		this.doctorTd = doctorTd;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getSpecialization() {
		return specialization;
	}
	public void setSpecialization(String specialization) {
		this.specialization = specialization;
	}
	public String getQualification() {
		return qualification;
	}
	public void setQualification(String qualification) {
		this.qualification = qualification;
	}
	public Integer getExperience() {
		return experience;
	}
	public void setExperience(Integer experience) {
		this.experience = experience;
	}
	
	public static DoctorDTO fromEntity(Doctor doctor) {
		return new DoctorDTO(
				doctor.getDoctor_Id(),
				doctor.getName(),
				doctor.getSpecialization(),
				doctor.getQualification(),
				doctor.getExperience());
	}
	
}
