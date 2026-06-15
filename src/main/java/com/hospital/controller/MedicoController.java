package com.hospital.controller;

import com.hospital.dto.MedicoRequest;
import com.hospital.dto.MedicoResponse;
import com.hospital.service.MedicoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/medicos")
public class MedicoController {

    private final MedicoService medicoService;

    public MedicoController(MedicoService medicoService) {
        this.medicoService = medicoService;
    }

    @PostMapping
    public ResponseEntity<MedicoResponse> create(@Valid @RequestBody MedicoRequest request) {
        MedicoResponse response = medicoService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<MedicoResponse>> findAll() {
        List<MedicoResponse> response = medicoService.findAll();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/top-consultas")
    public ResponseEntity<List<MedicoResponse>> findTopByConsultas() {
        List<MedicoResponse> response = medicoService.findTopByConsultas();
        return ResponseEntity.ok(response);
    }
}
