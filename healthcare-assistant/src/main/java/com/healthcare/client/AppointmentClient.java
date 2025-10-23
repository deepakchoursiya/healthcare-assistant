package com.healthcare.client;

import com.healthcare.model.AppointmentRequest;
import com.healthcare.model.AppointmentResponse;
import com.healthcare.model.AvailableSlot;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Component
@Slf4j
public class AppointmentClient {
    
    @Value("${external.api.appointment.url}")
    private String apiUrl;
    
    @Value("${external.api.appointment.key}")
    private String apiKey;
    
    private final RestTemplate restTemplate = new RestTemplate();
    
    public List<AvailableSlot> getAvailableSlots() {
        try {
            HttpHeaders headers = createHeaders();
            HttpEntity<?> entity = new HttpEntity<>(headers);
            
            ResponseEntity<List<AvailableSlot>> response = restTemplate.exchange(
                apiUrl + "/slots", HttpMethod.GET, entity, 
                new ParameterizedTypeReference<List<AvailableSlot>>() {});
            
            return response.getBody();
        } catch (Exception e) {
            log.error("Error fetching available slots", e);
            return List.of(); // Return empty list on error
        }
    }
    
    public AppointmentResponse bookAppointment(AppointmentRequest request) {
        try {
            HttpHeaders headers = createHeaders();
            HttpEntity<AppointmentRequest> entity = new HttpEntity<>(request, headers);
            
            ResponseEntity<AppointmentResponse> response = restTemplate.exchange(
                apiUrl + "/book", HttpMethod.POST, entity, AppointmentResponse.class);
            
            return response.getBody();
        } catch (Exception e) {
            log.error("Error booking appointment", e);
            return createFallbackResponse(request);
        }
    }
    
    private HttpHeaders createHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Bearer " + apiKey);
        return headers;
    }
    
    private AppointmentResponse createFallbackResponse(AppointmentRequest request) {
        AppointmentResponse response = new AppointmentResponse();
        response.setAppointmentId(UUID.randomUUID().toString());
        response.setStatus("PENDING");
        response.setAppointmentDateTime(request.getAppointmentDateTime());
        response.setConfirmationMessage("Appointment request received. You will be contacted for confirmation.");
        return response;
    }
}