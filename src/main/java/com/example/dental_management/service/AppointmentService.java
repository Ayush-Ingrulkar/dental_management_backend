package com.example.dental_management.service;

import java.time.LocalTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.dental_management.dto.AppointmentRequestDTO;
import com.example.dental_management.dto.AppointmentResponseDTO;
import com.example.dental_management.entity.Appointment;
import com.example.dental_management.entity.Doctor;
import com.example.dental_management.entity.DoctorAvailability;
import com.example.dental_management.entity.Patient;
import com.example.dental_management.exception.ConflictException;
import com.example.dental_management.exception.ResourceNotFoundException;
import com.example.dental_management.repository.AppointmentRepository;
import com.example.dental_management.repository.DoctorAvailabilityRepository;
import com.example.dental_management.repository.DoctorRepository;
import com.example.dental_management.repository.PatientRepository;

@Service
public class AppointmentService {

	private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;
    private final DoctorAvailabilityRepository doctorAvailabilityRepository;
    private boolean isDoctorAvailable(Doctor doctor, Appointment appointment) {
    	String day = appointment.getAppointmentDate().getDayOfWeek().name();
    	
    	List<DoctorAvailability> availabilities = doctorAvailabilityRepository.findAvailabilityByDoctorId(doctor.getDoctor_Id());
    	
    	for(DoctorAvailability availability: availabilities) {
    		if (availability.getDayOfWeek().equalsIgnoreCase(day)) {
    		LocalTime appointmentStart = appointment.getAppointmentTime();

    		LocalTime appointmentEnd = appointmentStart.plusMinutes(
    		        availability.getSlotDuration());
    		long minutesFromStart = java.time.Duration.between(
    		        availability.getStartTime(),
    		        appointmentStart
    		).toMinutes();

    		boolean validSlot = minutesFromStart % availability.getSlotDuration() == 0;

    		if (validSlot
    		        && !appointmentStart.isBefore(availability.getStartTime())
    		        && !appointmentEnd.isAfter(availability.getEndTime())) {

    		    return true;
    		}

    		}
    		
    	}
    	return false;
    }
    public List<AppointmentResponseDTO> getAppointmentsByPatientId(Integer patientId) {
        return appointmentRepository.findAppointmentsByPatientId(patientId).stream().map(AppointmentResponseDTO::fromEntity).toList();
    }
 // Fetch appointments belonging to the logged-in patient
    public List<AppointmentResponseDTO> getMyAppointments(String email) {

        return appointmentRepository.findAppointmentsByPatientEmail(email)
                .stream()
                .map(AppointmentResponseDTO::fromEntity)
                .toList();
    }

    // Cancel an appointment belonging to the logged-in patient
    @Transactional
    public AppointmentResponseDTO cancelMyAppointment(
            Integer appointmentId, String email) {

        Appointment appointment = appointmentRepository
                .findByIdAndPatientEmail(appointmentId, email)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Appointment not found for this patient."));

        if ("Cancelled".equalsIgnoreCase(appointment.getStatus())) {
            throw new ConflictException("Appointment is already cancelled.");
        }

        if ("Completed".equalsIgnoreCase(appointment.getStatus())) {
            throw new ConflictException("Completed appointments cannot be cancelled.");
        }

        appointment.setStatus("Cancelled");

        return AppointmentResponseDTO.fromEntity(
                appointmentRepository.save(appointment));
    }
    public AppointmentService(
            AppointmentRepository appointmentRepository,
            DoctorRepository doctorRepository,
            PatientRepository patientRepository,
            DoctorAvailabilityRepository doctorAvailabilityRepository) {

        this.appointmentRepository = appointmentRepository;
        this.doctorRepository = doctorRepository;
        this.patientRepository = patientRepository;
        this.doctorAvailabilityRepository = doctorAvailabilityRepository;
    }
    
    public AppointmentResponseDTO saveAppointment(
            Integer doctorId,
            Integer patientId,
            AppointmentRequestDTO appointmentDTO) {
    
        Doctor doctor = doctorRepository.findById(doctorId)
        		.orElseThrow(() -> new ResourceNotFoundException("Doctor not found with ID: " + doctorId));
        Patient patient = patientRepository.findById(patientId)
        		.orElseThrow(() -> new ResourceNotFoundException("Patient not found with ID: " + patientId));        
        Appointment appointment = new Appointment();
        appointment.setAppointmentDate(appointmentDTO.getAppointmentDate());
        appointment.setAppointmentTime(appointmentDTO.getAppointmentTime());
        appointment.setStatus(appointmentDTO.getStatus());
    	boolean alreadyBooked =
    	        appointmentRepository.existsByDoctorAndAppointmentDateAndAppointmentTime(
    	                doctor, appointment.getAppointmentDate(),
    	                appointment.getAppointmentTime());

    	if (alreadyBooked) {
    	    throw new ConflictException(
    	            "Doctor already has an appointment at this time.");
    	}
    	if(!isDoctorAvailable(doctor, appointment)) {
    		throw new ConflictException("Doctor is not available during this time.");    	}
    	
    	String day = appointment.getAppointmentDate().getDayOfWeek().name();
    	
    	List<DoctorAvailability> availabilities =
    	        doctorAvailabilityRepository.findAvailabilityByDoctorId(doctorId);

    	DoctorAvailability matchingAvailability =
    	        availabilities.stream()
    	                .filter(a -> a.getDayOfWeek().equalsIgnoreCase(day))
    	                .findFirst()
    	                .orElseThrow(() -> new ConflictException(
    	                        "Doctor is not available on this day."));

    	Integer slotDuration = matchingAvailability.getSlotDuration();

    	if (hasOverlappingAppointment(doctor, appointment, slotDuration)) {
    	    throw new ConflictException(
    	            "Doctor already has an overlapping appointment.");
    	}
    	appointment.setDoctor(doctor);
    	appointment.setPatient(patient);
        

        Appointment savedAppointment = appointmentRepository.save(appointment);

        return AppointmentResponseDTO.fromEntity(savedAppointment);
        }
    public List<AppointmentResponseDTO> getAllAppointments(){
    	return appointmentRepository.findAll().stream().map(AppointmentResponseDTO::fromEntity).toList();
    }
    public AppointmentResponseDTO getAppointmentById(Integer id) {

        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found" + id));

        return AppointmentResponseDTO.fromEntity(appointment);
    
    }
    public void deleteAppointment(Integer id) {
        appointmentRepository.deleteById(id);
    }
    public AppointmentResponseDTO cancelAppointment(Integer id) {
    	Appointment appointment = appointmentRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Appointment not Found" + id));
    	appointment.setStatus("Cancelled");
    		Appointment savedAppointment = appointmentRepository.save(appointment);
    		return AppointmentResponseDTO.fromEntity(savedAppointment);
    }
    public AppointmentResponseDTO completeAppointment(Integer id) {
    	Appointment appointment = appointmentRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Your Appointment Status Has Been Changed to Complete : "+id ));
    	appointment.setStatus("Completed");
    	Appointment completeAppointment = appointmentRepository.save(appointment);
    	return AppointmentResponseDTO.fromEntity(completeAppointment);
    	
    	
    }
    private boolean hasOverlappingAppointment(
            Doctor doctor, Appointment newAppointment, Integer slotDuration) {

        LocalTime newStart = newAppointment.getAppointmentTime();
        LocalTime newEnd = newStart.plusMinutes(slotDuration);

        List<Appointment> appointments =
                appointmentRepository.findByDoctorAndAppointmentDate(
                        doctor, newAppointment.getAppointmentDate());

        for (Appointment existing : appointments) {

            if ("Cancelled".equalsIgnoreCase(existing.getStatus())) {
                continue;
            }

            LocalTime existingStart = existing.getAppointmentTime();
            LocalTime existingEnd = existingStart.plusMinutes(slotDuration);

            if (newStart.isBefore(existingEnd)
                    && newEnd.isAfter(existingStart)) {
                return true;
            }
        }

        return false;
    }
   
    
}