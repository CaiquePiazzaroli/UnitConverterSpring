package com.unitConverter.unitConverter.controller;

import com.unitConverter.unitConverter.dto.ConversionRequestDTO;
import com.unitConverter.unitConverter.service.ConvertService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/convert")
public class ConverterController {

    private final ConvertService converterService;

    public ConverterController(ConvertService converterService) {
        this.converterService = converterService;
    }


    @PostMapping("/temperature")
    public ResponseEntity<?> convertTemperature(@Valid @RequestBody ConversionRequestDTO conversionRequestDTO) {
        Map<String, String> body = new HashMap<>();

        if(!(converterService.checkTempUnits(conversionRequestDTO.getFrom()) && converterService.checkTempUnits(conversionRequestDTO.getTo()))) {
            body.put("units","notok");
            return ResponseEntity.badRequest().body(body);
        }

        body.put("value", converterService.convertTemperature(conversionRequestDTO.getFrom(), conversionRequestDTO.getTo(), conversionRequestDTO.getValue()).toString());
        return ResponseEntity.ok().body(body);

    }

    @PostMapping("/length")
    public ResponseEntity<?> convertLength(@Valid @RequestBody ConversionRequestDTO conversionRequestDTO) {
        Map<String, String> response = new HashMap<>();

        if(!(converterService.checkLengthUnits(conversionRequestDTO.getFrom()) && converterService.checkLengthUnits(conversionRequestDTO.getTo()))) {
            response.put("Unit", "notOK");
            return ResponseEntity.badRequest().body(response);
        }

        response.put("value", converterService.convertLength(
                conversionRequestDTO.getFrom(),
                conversionRequestDTO.getTo(),
                conversionRequestDTO.getValue()).toString());

        return ResponseEntity.ok().body(response);

    }

    @PostMapping("/weight")
    public ResponseEntity<?> convertWright(@Valid @RequestBody ConversionRequestDTO conversionRequestDTO) {
        Map<String, String> body = new HashMap<>();

        if(!(converterService.checkWeightUnits(conversionRequestDTO.getFrom()) && converterService.checkWeightUnits(conversionRequestDTO.getTo()))) {
            body.put("Unit", "notOK for weight");
            return ResponseEntity.badRequest().body(body);
        }

        body.put("value", converterService.convertWeight(
                conversionRequestDTO.getFrom(),
                conversionRequestDTO.getTo(),
                conversionRequestDTO.getValue()).toString());

        return ResponseEntity.ok().body(body);
    }


}
