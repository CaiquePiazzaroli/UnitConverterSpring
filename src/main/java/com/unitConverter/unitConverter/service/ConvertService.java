package com.unitConverter.unitConverter.service;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;


@Service
public class ConvertService {

    private final List<String> TEMP_UNITS = List.of("c", "f", "k");

    private final Map<String, Double> LENGTH_UNITS = Map.of(
            "mm", 0.001,
            "cm", 0.01,
            "dc", 0.1,
            "m", 1.0,
            "dam", 10.0,
            "hm", 100.0,
            "km", 1000.0
    );

    private final Map<String, Double> WEIGHT_UNITS = Map.of(
            "mg", 0.001,
            "cg", 0.01,
            "dg", 0.1,
            "g", 1.0,
            "dag", 10.0,
            "hec", 100.0,
            "kg", 1000.0
    );

    public boolean checkTempUnits(String unit) {
        return TEMP_UNITS.contains(unit.toLowerCase());
    }

    public Double convertTemperature(String from, String to, double value) {

        Double celsius = null;

        if(from.equalsIgnoreCase("c")) {
            celsius = value;
        } else if(from.equalsIgnoreCase("f")) {
            celsius = (value - 32) / 1.8;
        } else if(from.equalsIgnoreCase("k")) {
            celsius = value - 273;
        }

        if(to.equalsIgnoreCase("c")) {
            return celsius;
        } else if(to.equalsIgnoreCase("f")) {
            return celsius * 1.8 + 32;
        } else if(to.equalsIgnoreCase("k")) {
            return celsius + 273;
        }

        return null;
    }

    public boolean checkLengthUnits(String unit) {
        return LENGTH_UNITS.containsKey(unit.toLowerCase());
    }

    public Double convertLength(String from, String to, double value) {
        double valueMeters = value  * LENGTH_UNITS.get(from);
        return valueMeters / LENGTH_UNITS.get(to);
    }

    public boolean checkWeightUnits(String unit) {
        return WEIGHT_UNITS.containsKey(unit.toLowerCase());
    }

    public Double convertWeight(String from, String to, double value) {
        double valueCentimeters = value * WEIGHT_UNITS.get(from);
        return valueCentimeters / WEIGHT_UNITS.get(to);
    }

}
