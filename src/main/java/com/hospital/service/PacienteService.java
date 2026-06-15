package com.hospital.service;

import com.hospital.dto.PacienteRequest;
import com.hospital.dto.PacienteResponse;
import com.hospital.entity.Paciente;
import com.hospital.exception.ResourceNotFoundException;
import com.hospital.repository.PacienteRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PacienteService {

    private final PacienteRepository pacienteRepository;

    public PacienteService(PacienteRepository pacienteRepository) {
        this.pacienteRepository = pacienteRepository;
    }

    public PacienteResponse create(PacienteRequest request) {
        Paciente paciente = new Paciente();
        paciente.setNome(request.getNome());
        paciente.setCpf(request.getCpf());
        paciente.setDataNascimento(request.getDataNascimento());
        paciente.setTelefone(request.getTelefone());
        return new PacienteResponse(pacienteRepository.save(paciente));
    }

    public PacienteResponse findById(Long id) {
        Paciente paciente = pacienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient", id));
        return new PacienteResponse(paciente);
    }

    public List<PacienteResponse> findAll() {
        return pacienteRepository.findAll()
                .stream()
                .map(PacienteResponse::new)
                .toList();
    }

    public void delete(Long id) {
        Paciente paciente = pacienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient", id));
        pacienteRepository.delete(paciente);
    }
}
