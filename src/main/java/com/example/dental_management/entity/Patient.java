package com.example.dental_management.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "patients")
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer patient_Id;

    private String name;
    private String email;
    private String phone;
	public Patient() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Patient(Integer patient_Id, String name, String email, String phone) {
		super();
		this.patient_Id = patient_Id;
		this.name = name;
		this.email = email;
		this.phone = phone;
	}
	public Integer getPatient_Id() {
		return patient_Id;
	}
	public void setPatient_Id(Integer patient_Id) {
		this.patient_Id = patient_Id;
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
    
    
}