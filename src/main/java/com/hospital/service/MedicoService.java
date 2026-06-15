package com.hospital.service;

import com.hospital.dto.MedicoRequest;
import com.hospital.dto.MedicoResponse;
import com.hospital.entity.Medico;
import com.hospital.repository.MedicoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MedicoService {

    private final MedicoRepository medicoRepository;

    public MedicoService(MedicoRepository medicoRepository) {
        this.medicoRepository = medicoRepository;
    }

    public MedicoResponse create(MedicoRequest request) {
        Medico medico = new Medico();
        medico.setNome(request.getNome());
        medico.setCrm(request.getCrm());
        medico.setEspecialidade(request.getEspecialidade());
        return new MedicoResponse(medicoRepository.save(medico));
    }

    public List<MedicoResponse> findAll() {
        return medicoRepository.findAll()
                .stream()
                .map(MedicoResponse::new)
                .toList();
    }

    public List<MedicoResponse> findTopByConsultas() {
        return medicoRepository.findAllOrderedByConsultasDesc()
                .stream()
                .map(MedicoResponse::new)
                .toList();
    }
}
