package com.example.dental_management.dto;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class AppointmentRequestDTO {
	@NotNull(message = "Appointment Date Should bot be null")
	@FutureOrPresent(message= "Put only Today's and Future Dates")
	private LocalDate appointmentDate;
	@NotNull(message = "Appointment Time is must")
	private LocalTime appointmentTime;
	@NotBlank(message = "Appointment status is required")
	private String status;
	public AppointmentRequestDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	public AppointmentRequestDTO(LocalDate appointmentDate, LocalTime appointmentTime, String status) {
		super();
		this.appointmentDate = appointmentDate;
		this.appointmentTime = appointmentTime;
		this.status = status;
	}
	public LocalDate getAppointmentDate() {
		return appointmentDate;
	}
	public void setAppointmentDate(LocalDate appointmentDate) {
		this.appointmentDate = appointmentDate;
	}
	public LocalTime getAppointmentTime() {
		return appointmentTime;
	}
	public void setAppointmentTime(LocalTime appointmentTime) {
		this.appointmentTime = appointmentTime;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	
}
