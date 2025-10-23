package com.healthcare.controller;

import com.healthcare.model.SymptomRequest;
import com.healthcare.model.SymptomResponse;
import com.healthcare.service.SymptomService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/symptoms")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
@Tag(name = "Symptom Checker", description = "API for symptom analysis")
public class SymptomController {
    
    private final SymptomService symptomService;
    
    @PostMapping("/check")
    @Operation(summary = "Analyze symptoms", description = "Analyze patient symptoms and provide recommendations")
    public ResponseEntity<SymptomResponse> checkSymptoms(@Valid @RequestBody SymptomRequest request) {
        try {
            SymptomResponse response = symptomService.analyzeSymptoms(request);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}