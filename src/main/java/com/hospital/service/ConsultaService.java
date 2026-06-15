package com.hospital.service;

import com.hospital.dto.ConsultaRequest;
import com.hospital.dto.ConsultaResponse;
import com.hospital.entity.Consulta;
import com.hospital.entity.Medico;
import com.hospital.entity.Paciente;
import com.hospital.exception.ResourceNotFoundException;
import com.hospital.repository.ConsultaRepository;
import com.hospital.repository.MedicoRepository;
import com.hospital.repository.PacienteRepository;
import org.springframework.stereotype.Service;

@Service
public class ConsultaService {

    private final ConsultaRepository consultaRepository;
    private final PacienteRepository pacienteRepository;
    private final MedicoRepository medicoRepository;

    public ConsultaService(ConsultaRepository consultaRepository,
                           PacienteRepository pacienteRepository,
                           MedicoRepository medicoRepository) {
        this.consultaRepository = consultaRepository;
        this.pacienteRepository = pacienteRepository;
        this.medicoRepository = medicoRepository;
    }

    public ConsultaResponse create(ConsultaRequest request) {
        Paciente paciente = pacienteRepository.findById(request.getPacienteId())
                .orElseThrow(() -> new ResourceNotFoundException("Patient", request.getPacienteId()));
        Medico medico = medicoRepository.findById(request.getMedicoId())
                .orElseThrow(() -> new ResourceNotFoundException("Doctor", request.getMedicoId()));

        Consulta consulta = new Consulta();
        consulta.setDataConsulta(request.getDataConsulta());
        consulta.setObservacoes(request.getObservacoes());
        consulta.setPaciente(paciente);
        consulta.setMedico(medico);

        return new ConsultaResponse(consultaRepository.save(consulta));
    }
}
