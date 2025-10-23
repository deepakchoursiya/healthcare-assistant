package com.healthcare.client;

import com.healthcare.model.SymptomRequest;
import com.healthcare.model.SymptomResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import java.util.Map;
import java.util.List;
import java.util.Arrays;

@Component
@Slf4j
public class SymptomCheckerClient {
    
    @Value("${external.api.symptom-checker.url}")
    private String apiUrl;
    
    @Value("${external.api.symptom-checker.key}")
    private String apiKey;
    
    private final RestTemplate restTemplate = new RestTemplate();
    
    public SymptomResponse checkSymptoms(SymptomRequest request) {
        // Use mock response for now since API is not working
        return createMockResponse(request);
    }
    
    private SymptomResponse createMockResponse(SymptomRequest request) {
        SymptomResponse response = new SymptomResponse();
        
        String symptoms = String.join(", ", request.getSymptoms()).toLowerCase();
        
        if (symptoms.contains("fever") || symptoms.contains("headache") || symptoms.contains("fatigue")) {
            response.setDiagnosis("Possible viral infection or flu-like illness");
            response.setSeverity("MODERATE");
            response.setRecommendation("Rest, stay hydrated, monitor temperature. See doctor if symptoms worsen or persist beyond 3-5 days.");
            response.setPossibleConditions(Arrays.asList("Common Cold", "Influenza", "Viral Infection"));
        } else if (symptoms.contains("cough") || symptoms.contains("sore throat")) {
            response.setDiagnosis("Upper respiratory tract symptoms");
            response.setSeverity("LOW");
            response.setRecommendation("Warm liquids, throat lozenges, rest. Consult doctor if symptoms persist.");
            response.setPossibleConditions(Arrays.asList("Common Cold", "Throat Infection", "Allergies"));
        } else if (symptoms.contains("chest") || symptoms.contains("breathing") || symptoms.contains("shortness")) {
            response.setDiagnosis("Respiratory concern requiring evaluation");
            response.setSeverity("HIGH");
            response.setRecommendation("Seek immediate medical attention for breathing difficulties.");
            response.setPossibleConditions(Arrays.asList("Asthma", "Bronchitis", "Pneumonia"));
        } else if (symptoms.contains("stomach") || symptoms.contains("nausea") || symptoms.contains("vomiting")) {
            response.setDiagnosis("Gastrointestinal symptoms");
            response.setSeverity("MODERATE");
            response.setRecommendation("Stay hydrated, bland diet, rest. See doctor if severe or persistent.");
            response.setPossibleConditions(Arrays.asList("Gastroenteritis", "Food Poisoning", "Stomach Bug"));
        } else {
            response.setDiagnosis("General symptoms requiring evaluation");
            response.setSeverity("LOW");
            response.setRecommendation("Monitor symptoms and consult healthcare provider if they persist or worsen.");
            response.setPossibleConditions(Arrays.asList("Minor ailment", "Stress-related symptoms"));
        }
        
        response.setDisclaimer("This is a mock analysis for demonstration. Always consult a qualified healthcare professional for proper medical advice.");
        return response;
    }
    
    private String createPrompt(SymptomRequest request) {
        return String.format(
            "As a medical AI assistant, analyze these symptoms:\n\n" +
            "Patient: %s\n" +
            "Age: %s\n" +
            "Gender: %s\n" +
            "Symptoms: %s\n\n" +
            "Please provide a clear analysis including:\n" +
            "1. Most likely diagnosis or condition\n" +
            "2. Severity level (LOW, MODERATE, or HIGH)\n" +
            "3. Recommended next steps or treatment\n" +
            "4. When to seek medical attention\n\n" +
            "Keep the response concise and medically accurate.",
            request.getPatientName(),
            request.getAge() != null ? request.getAge().toString() : "not provided",
            request.getGender() != null ? request.getGender() : "not specified",
            String.join(", ", request.getSymptoms())
        );
    }
    
    private SymptomResponse parseAIResponse(Map<String, Object> aiResponse, SymptomRequest request) {
        try {
            List<Map<String, Object>> choices = (List<Map<String, Object>>) aiResponse.get("choices");
            Map<String, Object> message = (Map<String, Object>) choices.get(0).get("message");
            String content = (String) message.get("content");
            
            log.info("AI Response: {}", content);
            
            SymptomResponse response = new SymptomResponse();
            
            // Extract information from AI response
            String lowerContent = content.toLowerCase();
            
            // Extract diagnosis
            if (lowerContent.contains("diagnosis") || lowerContent.contains("condition")) {
                String[] sentences = content.split("[.!?]");
                for (String sentence : sentences) {
                    if (sentence.toLowerCase().contains("diagnosis") || sentence.toLowerCase().contains("condition")) {
                        response.setDiagnosis(sentence.trim());
                        break;
                    }
                }
            }
            
            // Extract severity
            if (lowerContent.contains("high") || lowerContent.contains("severe") || lowerContent.contains("urgent")) {
                response.setSeverity("HIGH");
            } else if (lowerContent.contains("moderate") || lowerContent.contains("medium")) {
                response.setSeverity("MODERATE");
            } else {
                response.setSeverity("LOW");
            }
            
            // Extract recommendation
            if (lowerContent.contains("recommend") || lowerContent.contains("should") || lowerContent.contains("advice")) {
                String[] sentences = content.split("[.!?]");
                for (String sentence : sentences) {
                    String lower = sentence.toLowerCase();
                    if (lower.contains("recommend") || lower.contains("should") || lower.contains("advice")) {
                        response.setRecommendation(sentence.trim());
                        break;
                    }
                }
            }
            
            // Set defaults if extraction failed
            if (response.getDiagnosis() == null || response.getDiagnosis().isEmpty()) {
                response.setDiagnosis("Based on the symptoms provided: " + content.substring(0, Math.min(150, content.length())));
            }
            if (response.getRecommendation() == null || response.getRecommendation().isEmpty()) {
                response.setRecommendation("Please consult a healthcare professional for proper evaluation and treatment.");
            }
            
            // Extract possible conditions
            List<String> conditions = Arrays.asList(
                "Common cold", "Flu", "Viral infection", "Bacterial infection", 
                "Allergic reaction", "Stress-related symptoms"
            );
            response.setPossibleConditions(conditions);
            
            response.setDisclaimer("This AI analysis is for informational purposes only and is not a substitute for professional medical advice. Always consult a qualified healthcare provider for proper diagnosis and treatment.");
            
            return response;
        } catch (Exception e) {
            log.error("Error parsing AI response: {}", e.getMessage());
            return createFallbackResponse(request);
        }
    }
    
    private SymptomResponse createFallbackResponse(SymptomRequest request) {
        SymptomResponse response = new SymptomResponse();
        response.setDiagnosis("Unable to analyze symptoms at this time");
        response.setSeverity("UNKNOWN");
        response.setRecommendation("Please consult with a healthcare professional");
        response.setDisclaimer("This is not a medical diagnosis. Always consult a doctor.");
        return response;
    }
}