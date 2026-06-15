package com.hospital.dto;

import jakarta.validation.constraints.NotBlank;

public class MedicoRequest {

    @NotBlank(message = "Name is required")
    private String nome;

    @NotBlank(message = "CRM is required")
    private String crm;

    @NotBlank(message = "Specialty is required")
    private String especialidade;

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCrm() { return crm; }
    public void setCrm(String crm) { this.crm = crm; }

    public String getEspecialidade() { return especialidade; }
    public void setEspecialidade(String especialidade) { this.especialidade = especialidade; }
}
