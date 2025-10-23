package com.healthcare.model;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class AppointmentResponse {
    private String appointmentId;
    private String status;
    private LocalDateTime appointmentDateTime;
    private String doctorName;
    private String location;
    private String confirmationMessage;
}