package com.healthcare.controller;

import com.healthcare.model.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/mock")
@CrossOrigin(origins = "http://localhost:3000")
public class MockApiController {
    
    @PostMapping("/symptom-check")
    public ResponseEntity<SymptomResponse> mockSymptomCheck(@RequestBody SymptomRequest request) {
        SymptomResponse response = new SymptomResponse();
        
        // Simple mock logic based on symptoms
        String firstSymptom = request.getSymptoms().get(0).toLowerCase();
        
        if (firstSymptom.contains("fever") || firstSymptom.contains("headache")) {
            response.setDiagnosis("Possible viral infection");
            response.setSeverity("MODERATE");
            response.setRecommendation("Rest, hydration, and monitor symptoms. See doctor if worsens.");
            response.setPossibleConditions(Arrays.asList("Common Cold", "Flu", "Viral Infection"));
        } else if (firstSymptom.contains("chest") || firstSymptom.contains("breathing")) {
            response.setDiagnosis("Respiratory concern");
            response.setSeverity("HIGH");
            response.setRecommendation("Seek immediate medical attention");
            response.setPossibleConditions(Arrays.asList("Asthma", "Bronchitis", "Pneumonia"));
        } else {
            response.setDiagnosis("General symptoms");
            response.setSeverity("LOW");
            response.setRecommendation("Monitor symptoms and consult doctor if persistent");
            response.setPossibleConditions(Arrays.asList("Minor ailment", "Stress-related"));
        }
        
        response.setDisclaimer("This is a mock response for testing. Not for actual medical use.");
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/appointments/slots")
    public ResponseEntity<List<AvailableSlot>> mockAvailableSlots() {
        List<AvailableSlot> slots = Arrays.asList(
            createSlot(LocalDateTime.now().plusDays(1).withHour(9).withMinute(0), "Dr. Smith", "General Medicine"),
            createSlot(LocalDateTime.now().plusDays(1).withHour(11).withMinute(0), "Dr. Johnson", "Cardiology"),
            createSlot(LocalDateTime.now().plusDays(2).withHour(14).withMinute(0), "Dr. Brown", "Dermatology"),
            createSlot(LocalDateTime.now().plusDays(3).withHour(10).withMinute(0), "Dr. Davis", "General Medicine")
        );
        return ResponseEntity.ok(slots);
    }
    
    @PostMapping("/appointments/book")
    public ResponseEntity<AppointmentResponse> mockBookAppointment(@RequestBody AppointmentRequest request) {
        AppointmentResponse response = new AppointmentResponse();
        response.setAppointmentId("APT-" + UUID.randomUUID().toString().substring(0, 8));
        response.setStatus("CONFIRMED");
        response.setAppointmentDateTime(request.getAppointmentDateTime());
        response.setDoctorName("Dr. Smith");
        response.setLocation("Healthcare Center - Room 101");
        response.setConfirmationMessage("Your appointment has been successfully booked!");
        return ResponseEntity.ok(response);
    }
    
    private AvailableSlot createSlot(LocalDateTime dateTime, String doctor, String specialty) {
        AvailableSlot slot = new AvailableSlot();
        slot.setDateTime(dateTime);
        slot.setDoctorName(doctor);
        slot.setSpecialty(specialty);
        slot.setAvailable(true);
        return slot;
    }
}