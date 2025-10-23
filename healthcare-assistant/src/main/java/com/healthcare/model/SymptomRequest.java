package com.healthcare.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;
import java.util.List;

@Data
public class SymptomRequest {
    @NotEmpty(message = "Symptoms cannot be empty")
    private List<String> symptoms;
    
    private Integer age;
    private String gender;
    
    @NotBlank(message = "Patient name is required")
    private String patientName;
}