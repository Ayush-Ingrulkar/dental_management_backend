package com.example.dental_management.dto;

import java.time.LocalDate;
import java.time.LocalTime;

import com.example.dental_management.entity.Appointment;

public class AppointmentResponseDTO {
	 private Integer appointmentId;
	    private Integer doctorId;
	    private Integer patientId;
	    private LocalDate appointmentDate;
	    private LocalTime appointmentTime;
	    private String status;
		public AppointmentResponseDTO() {
			super();
			// TODO Auto-generated constructor stub
		}
		public AppointmentResponseDTO(Integer appointmentId, Integer doctorId, Integer patientId,
				LocalDate appointmentDate, LocalTime appointmentTime, String status) {
			super();
			this.appointmentId = appointmentId;
			this.doctorId = doctorId;
			this.patientId = patientId;
			this.appointmentDate = appointmentDate;
			this.appointmentTime = appointmentTime;
			this.status = status;
		}
		public Integer getAppointmentId() {
			return appointmentId;
		}
		public void setAppointmentId(Integer appointmentId) {
			this.appointmentId = appointmentId;
		}
		public Integer getDoctorId() {
			return doctorId;
		}
		public void setDoctorId(Integer doctorId) {
			this.doctorId = doctorId;
		}
		public Integer getPatientId() {
			return patientId;
		}
		public void setPatientId(Integer patientId) {
			this.patientId = patientId;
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
	    public static AppointmentResponseDTO fromEntity(Appointment appointment) {
	    	AppointmentResponseDTO dto = new AppointmentResponseDTO();
	    	
	    	dto.setAppointmentId(appointment.getAppointmentId());
	    	 dto.setDoctorId(appointment.getDoctor().getDoctor_Id());
	    	    dto.setPatientId(appointment.getPatient().getPatient_Id());
	    	    dto.setAppointmentDate(appointment.getAppointmentDate());
	    	    dto.setAppointmentTime(appointment.getAppointmentTime());
	    	    dto.setStatus(appointment.getStatus());

	    	    return dto;
	    	    
	    }
}
