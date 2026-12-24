package com.example.dental_management.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.dental_management.dto.AppointmentRequestDTO;
import com.example.dental_management.dto.AppointmentResponseDTO;
import com.example.dental_management.service.AppointmentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @PostMapping("/{doctorId}/{patientId}")
    public AppointmentResponseDTO saveAppointment(
            @PathVariable Integer doctorId,
            @PathVariable Integer patientId,
            @Valid @RequestBody AppointmentRequestDTO appointmentDTO) {

        return appointmentService.saveAppointment(
                doctorId, patientId, appointmentDTO);
    }
    @PostMapping("/my-appointment/{doctorId}")
public AppointmentResponseDTO bookMyAppointment(
        @PathVariable Integer doctorId,
        @Valid @RequestBody AppointmentRequestDTO appointmentDTO,
        Authentication authentication) {

    return appointmentService.bookMyAppointment(
            doctorId,
            authentication.getName(),
            appointmentDTO);
    }
    @GetMapping("/my-appointments")
    public List<AppointmentResponseDTO> getMyAppointments(
            Authentication authentication) {

        String email = authentication.getName();

        return appointmentService.getMyAppointments(email);
    }
    @GetMapping
    public List<AppointmentResponseDTO> getAllAppointments() {
        return appointmentService.getAllAppointments();
    }
    @GetMapping("/{id}")
    public AppointmentResponseDTO getAppointmentById(@PathVariable Integer id) {
        return appointmentService.getAppointmentById(id);
    }
    @DeleteMapping("/{id}")
    public String deleteAppointment(@PathVariable Integer id) {
        appointmentService.deleteAppointment(id);
        return "Appointment deleted successfully";
    }
    @PatchMapping("/{id}/cancel")
    public AppointmentResponseDTO cancelAppointment(@PathVariable Integer id) {
    	return appointmentService.cancelAppointment(id);
    }
    @PatchMapping("/{id}/complete")
    public AppointmentResponseDTO completeAppointment(@PathVariable Integer id) {
    	return appointmentService.completeAppointment(id);
    }
    @PatchMapping("/{id}/my-cancel")
    public ResponseEntity<AppointmentResponseDTO> cancelMyAppointment(
            @PathVariable Integer id,
            Authentication authentication) {

        AppointmentResponseDTO response =
                appointmentService.cancelMyAppointment(
                        id, authentication.getName());

        return ResponseEntity.ok(response);
    }
    @GetMapping("/patient/{patientId}")
    public List<AppointmentResponseDTO> getAppointmentsByPatientId(
            @PathVariable Integer patientId) {

        return appointmentService.getAppointmentsByPatientId(patientId);
    }
}