package com.hospital.controller;

import com.hospital.dto.ConsultaRequest;
import com.hospital.dto.ConsultaResponse;
import com.hospital.service.ConsultaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/consultas")
public class ConsultaController {

    private final ConsultaService consultaService;

    public ConsultaController(ConsultaService consultaService) {
        this.consultaService = consultaService;
    }

    @PostMapping
    public ResponseEntity<ConsultaResponse> create(@Valid @RequestBody ConsultaRequest request) {
        ConsultaResponse response = consultaService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
