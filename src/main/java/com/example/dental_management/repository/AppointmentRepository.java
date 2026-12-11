package com.example.dental_management.repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.dental_management.entity.Appointment;
import com.example.dental_management.entity.Doctor;

public interface AppointmentRepository extends JpaRepository<Appointment,Integer>{
	boolean existsByDoctorAndAppointmentDateAndAppointmentTime(
	        Doctor doctor,
	        LocalDate appointmentDate,
	        LocalTime appointmentTime
	);
	@Query("SELECT a FROM Appointment a WHERE a.patient.patient_Id = :patientId")
	List<Appointment> findAppointmentsByPatientId(
	        @Param("patientId") Integer patientId);
	List<Appointment> findByDoctorAndAppointmentDate(Doctor doctor, LocalDate appointmentDate);
	
	// Find appointments belonging to a patient using their email
	@Query("SELECT a FROM Appointment a WHERE a.patient.email = :email")
	List<Appointment> findAppointmentsByPatientEmail(
	        @Param("email") String email);

	// Find a specific appointment belonging to a particular patient
	@Query("SELECT a FROM Appointment a WHERE a.appointmentId = :appointmentId AND a.patient.email = :email")
	Optional<Appointment> findByIdAndPatientEmail(
	        @Param("appointmentId") Integer appointmentId,
	        @Param("email") String email);
	}


