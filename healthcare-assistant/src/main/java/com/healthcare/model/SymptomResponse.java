package com.healthcare.model;

import lombok.Data;
import java.util.List;

@Data
public class SymptomResponse {
    private String diagnosis;
    private String severity;
    private String recommendation;
    private List<String> possibleConditions;
    private String disclaimer;
}