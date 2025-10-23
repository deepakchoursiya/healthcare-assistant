package com.healthcare.model;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class AvailableSlot {
    private LocalDateTime dateTime;
    private String doctorName;
    private String specialty;
    private boolean available;
}