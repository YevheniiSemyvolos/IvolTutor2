package com.ivoltutor.dto;

import java.math.BigDecimal;

public record CreateStudentRequest(
        int id,
        String firstName,
        String lastName,
        String email,
        BigDecimal hourlyRate
) {}