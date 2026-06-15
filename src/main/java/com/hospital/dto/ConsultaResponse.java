package com.hospital.dto;

import com.hospital.entity.Consulta;
import java.time.LocalDateTime;

public class ConsultaResponse {

    private Long id;
    private LocalDateTime dataConsulta;
    private String observacoes;
    private Long pacienteId;
    private String pacienteNome;
    private Long medicoId;
    private String medicoNome;

    public ConsultaResponse() {}

    public ConsultaResponse(Consulta consulta) {
        this.id = consulta.getId();
        this.dataConsulta = consulta.getDataConsulta();
        this.observacoes = consulta.getObservacoes();
        this.pacienteId = consulta.getPaciente().getId();
        this.pacienteNome = consulta.getPaciente().getNome();
        this.medicoId = consulta.getMedico().getId();
        this.medicoNome = consulta.getMedico().getNome();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDateTime getDataConsulta() { return dataConsulta; }
    public void setDataConsulta(LocalDateTime dataConsulta) { this.dataConsulta = dataConsulta; }

    public String getObservacoes() { return observacoes; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }

    public Long getPacienteId() { return pacienteId; }
    public void setPacienteId(Long pacienteId) { this.pacienteId = pacienteId; }

    public String getPacienteNome() { return pacienteNome; }
    public void setPacienteNome(String pacienteNome) { this.pacienteNome = pacienteNome; }

    public Long getMedicoId() { return medicoId; }
    public void setMedicoId(Long medicoId) { this.medicoId = medicoId; }

    public String getMedicoNome() { return medicoNome; }
    public void setMedicoNome(String medicoNome) { this.medicoNome = medicoNome; }
}
