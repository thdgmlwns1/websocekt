package com.example.demo.dto;

import java.time.LocalDate;

public record SpaceRequest(
        String title,
        String description,
        LocalDate startDate,
        LocalDate endDate
) {}

