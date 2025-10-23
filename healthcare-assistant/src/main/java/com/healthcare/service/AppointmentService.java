package com.healthcare.service;

import com.healthcare.client.AppointmentClient;
import com.healthcare.model.AppointmentRequest;
import com.healthcare.model.AppointmentResponse;
import com.healthcare.model.AvailableSlot;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class AppointmentService {
    
    private final AppointmentClient appointmentClient;
    
    public List<AvailableSlot> getAvailableSlots() {
        log.info("Fetching available appointment slots");
        return appointmentClient.getAvailableSlots();
    }
    
    public AppointmentResponse bookAppointment(AppointmentRequest request) {
        log.info("Booking appointment for patient: {}", request.getPatientName());
        
        // Basic validation
        if (request.getAppointmentDateTime().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Appointment cannot be scheduled in the past");
        }
        
        return appointmentClient.bookAppointment(request);
    }
}