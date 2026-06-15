package com.hospital.dto;

import com.hospital.entity.Medico;

public class MedicoResponse {

    private Long id;
    private String nome;
    private String crm;
    private String especialidade;
    private int totalConsultas;

    public MedicoResponse() {}

    public MedicoResponse(Medico medico) {
        this.id = medico.getId();
        this.nome = medico.getNome();
        this.crm = medico.getCrm();
        this.especialidade = medico.getEspecialidade();
        this.totalConsultas = medico.getConsultas() != null ? medico.getConsultas().size() : 0;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCrm() { return crm; }
    public void setCrm(String crm) { this.crm = crm; }

    public String getEspecialidade() { return especialidade; }
    public void setEspecialidade(String especialidade) { this.especialidade = especialidade; }

    public int getTotalConsultas() { return totalConsultas; }
    public void setTotalConsultas(int totalConsultas) { this.totalConsultas = totalConsultas; }
}
