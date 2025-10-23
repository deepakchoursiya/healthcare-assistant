package com.healthcare.service;

import com.healthcare.client.SymptomCheckerClient;
import com.healthcare.model.SymptomRequest;
import com.healthcare.model.SymptomResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class SymptomService {
    
    private final SymptomCheckerClient symptomCheckerClient;
    
    public SymptomResponse analyzeSymptoms(SymptomRequest request) {
        log.info("Analyzing symptoms for patient: {}", request.getPatientName());
        
        // Add basic validation
        if (request.getSymptoms() == null || request.getSymptoms().isEmpty()) {
            throw new IllegalArgumentException("Symptoms cannot be empty");
        }
        
        SymptomResponse response = symptomCheckerClient.checkSymptoms(request);
        
        // Ensure disclaimer is always present
        if (response.getDisclaimer() == null) {
            response.setDisclaimer("This is not a medical diagnosis. Always consult a healthcare professional.");
        }
        
        return response;
    }
}