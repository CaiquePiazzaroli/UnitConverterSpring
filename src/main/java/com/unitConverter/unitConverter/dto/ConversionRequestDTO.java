package com.unitConverter.unitConverter.dto;

import jakarta.validation.constraints.NotNull;

public class ConversionRequestDTO {

    @NotNull(message = "O campo from está nulo")
    private String from;

    @NotNull(message = "O campo to está nulo")
    private String to;

    @NotNull(message = "O campo value está nulo")
    private double value;

    public ConversionRequestDTO() {}

    public ConversionRequestDTO(String from, String to, double value) {
        this.from = from;
        this.to = to;
        this.value = value;
    }

    public String getFrom() {
        return from;
    }

    public String getTo() {
        return to;
    }

    public double getValue() {
        return value;
    }

}
