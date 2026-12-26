package com.ivoltutor.dto;

import java.math.BigDecimal;

public record UpdateHourlyRateRequest(
        BigDecimal hourlyRate
) {}