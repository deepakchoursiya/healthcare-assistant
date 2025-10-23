package com.healthcare.controller;

import com.healthcare.model.AppointmentRequest;
import com.healthcare.model.AppointmentResponse;
import com.healthcare.model.AvailableSlot;
import com.healthcare.service.AppointmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/appointments")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
@Tag(name = "Appointment Scheduler", description = "API for appointment management")
public class AppointmentController {
    
    private final AppointmentService appointmentService;
    
    @GetMapping("/slots")
    @Operation(summary = "Get available slots", description = "Retrieve all available appointment slots")
    public ResponseEntity<List<AvailableSlot>> getAvailableSlots() {
        List<AvailableSlot> slots = appointmentService.getAvailableSlots();
        return ResponseEntity.ok(slots);
    }
    
    @PostMapping("/book")
    @Operation(summary = "Book appointment", description = "Book a new appointment")
    public ResponseEntity<AppointmentResponse> bookAppointment(@Valid @RequestBody AppointmentRequest request) {
        try {
            AppointmentResponse response = appointmentService.bookAppointment(request);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}