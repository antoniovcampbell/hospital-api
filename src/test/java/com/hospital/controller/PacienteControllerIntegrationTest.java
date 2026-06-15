package com.hospital.controller;

import com.hospital.dto.PacienteRequest;
import com.hospital.dto.PacienteResponse;
import com.hospital.entity.Paciente;
import com.hospital.repository.PacienteRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
@ActiveProfiles("test")
@WithMockUser(username = "admin", roles = "ADMIN")
class PacienteControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private PacienteRepository pacienteRepository;

    @BeforeEach
    void setUp() {
        pacienteRepository.deleteAll();
    }

    @Test
    void testCreatePaciente() throws Exception {
        PacienteRequest request = new PacienteRequest();
        request.setNome("John Silva");
        request.setCpf("12345678901");
        request.setDataNascimento(LocalDate.of(1985, 3, 15));
        request.setTelefone("11999999999");

        MvcResult result = mockMvc.perform(post("/api/pacientes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.nome").value("John Silva"))
                .andExpect(jsonPath("$.cpf").value("12345678901"))
                .andReturn();

        String json = result.getResponse().getContentAsString();
        PacienteResponse response = objectMapper.readValue(json, PacienteResponse.class);
        assertThat(response.getId()).isPositive();
    }

    @Test
    void testFindPacienteById() throws Exception {
        Paciente paciente = pacienteRepository.save(
                new Paciente("Mary Oliveira", "98765432100", LocalDate.of(1990, 7, 22), "11988888888"));

        mockMvc.perform(get("/api/pacientes/{id}", paciente.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(paciente.getId()))
                .andExpect(jsonPath("$.nome").value("Mary Oliveira"))
                .andExpect(jsonPath("$.cpf").value("98765432100"));
    }

    @Test
    void testListAllPacientes() throws Exception {
        pacienteRepository.save(new Paciente("John Silva", "12345678901", LocalDate.of(1985, 3, 15), "11999999999"));
        pacienteRepository.save(new Paciente("Mary Oliveira", "98765432100", LocalDate.of(1990, 7, 22), "11988888888"));

        mockMvc.perform(get("/api/pacientes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].nome").isString())
                .andExpect(jsonPath("$[1].nome").isString());
    }

    @Test
    void testDeletePaciente() throws Exception {
        Paciente paciente = pacienteRepository.save(
                new Paciente("John Silva", "12345678901", LocalDate.of(1985, 3, 15), "11999999999"));

        mockMvc.perform(delete("/api/pacientes/{id}", paciente.getId()))
                .andExpect(status().isNoContent());

        assertThat(pacienteRepository.findById(paciente.getId())).isEmpty();
    }

    @Test
    void testFindPacienteNotFound() throws Exception {
        mockMvc.perform(get("/api/pacientes/{id}", 999L))
                .andExpect(status().isNotFound());
    }
}
