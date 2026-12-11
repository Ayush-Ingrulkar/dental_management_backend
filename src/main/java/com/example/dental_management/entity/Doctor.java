package com.example.dental_management.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
@Entity
@Table(name = "doctors")
public class Doctor {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer doctor_Id;
	private String name;
	private String specialization;
	private String qualification;
	private Integer experience;
	public Doctor() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Doctor(Integer doctor_Id, String name, String specialization, String qualification, Integer experience) {
		super();
		this.doctor_Id = doctor_Id;
		this.name = name;
		this.specialization = specialization;
		this.qualification = qualification;
		this.experience = experience;
	}
	public Integer getDoctor_Id() {
		return doctor_Id;
	}
	public void setDoctor_Id(Integer doctor_Id) {
		this.doctor_Id = doctor_Id;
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
	
}
