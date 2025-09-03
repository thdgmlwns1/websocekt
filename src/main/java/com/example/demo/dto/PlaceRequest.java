package com.example.demo.dto;

public record PlaceRequest(
        String name,
        String address,
        double latitude,
        double longitude
) {}

