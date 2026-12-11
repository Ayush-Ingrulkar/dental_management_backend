package com.example.dental_management.entity;

import java.time.LocalTime;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "doctor_availability")
public class DoctorAvailability {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY )
	private Integer availability_id;
	
	@ManyToOne
    @JoinColumn(name = "doctor_id")
	private Doctor doctor;

	
	private String dayOfWeek;
	private LocalTime startTime;
	private LocalTime endTime;
	private Integer slotDuration;
	
	public DoctorAvailability() {
		super();
		// TODO Auto-generated constructor stub
	}
	public DoctorAvailability(Integer availability_id, String dayOfWeek, LocalTime startTime, LocalTime endTime,
			Integer slotDuration, Doctor doctor) {
		super();
		this.availability_id = availability_id;
		this.dayOfWeek = dayOfWeek;
		this.startTime = startTime;
		this.endTime = endTime;
		this.slotDuration = slotDuration;
		this.doctor = doctor;
	}
	public Integer getAvailability_id() {
		return availability_id;
	}
	public void setAvailability_id(Integer availability_id) {
		this.availability_id = availability_id;
	}
	public String getDayOfWeek() {
		return dayOfWeek;
	}
	public void setDayOfWeek(String dayOfWeek) {
		this.dayOfWeek = dayOfWeek;
	}
	public LocalTime getStartTime() {
		return startTime;
	}
	public void setStartTime(LocalTime startTime) {
		this.startTime = startTime;
	}
	public LocalTime getEndTime() {
		return endTime;
	}
	public void setEndTime(LocalTime endTime) {
		this.endTime = endTime;
	}
	public Integer getSlotDuration() {
		return slotDuration;
	}
	public void setSlotDuration(Integer slotDuration) {
		this.slotDuration = slotDuration;
	}
	public Doctor getDoctor() {
		return doctor;
	}
	public void setDoctor(Doctor doctor) {
		this.doctor = doctor;
	}
	
	
}
