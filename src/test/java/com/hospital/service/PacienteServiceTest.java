package com.hospital.service;

import com.hospital.dto.PacienteRequest;
import com.hospital.dto.PacienteResponse;
import com.hospital.entity.Paciente;
import com.hospital.exception.ResourceNotFoundException;
import com.hospital.repository.PacienteRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PacienteServiceTest {

    @Mock
    private PacienteRepository pacienteRepository;

    @InjectMocks
    private PacienteService pacienteService;

    private Paciente paciente;
    private PacienteRequest request;

    @BeforeEach
    void setUp() {
        paciente = new Paciente("John Silva", "12345678901", LocalDate.of(1985, 3, 15), "11999999999");
        paciente.setId(1L);

        request = new PacienteRequest();
        request.setNome("John Silva");
        request.setCpf("12345678901");
        request.setDataNascimento(LocalDate.of(1985, 3, 15));
        request.setTelefone("11999999999");
    }

    @Test
    void testCreatePaciente() {
        when(pacienteRepository.save(any(Paciente.class))).thenReturn(paciente);

        PacienteResponse response = pacienteService.create(request);

        assertNotNull(response);
        assertEquals("John Silva", response.getNome());
        assertEquals("12345678901", response.getCpf());
        assertEquals(LocalDate.of(1985, 3, 15), response.getDataNascimento());
        assertEquals("11999999999", response.getTelefone());
        verify(pacienteRepository, times(1)).save(any(Paciente.class));
    }

    @Test
    void testFindById() {
        when(pacienteRepository.findById(1L)).thenReturn(Optional.of(paciente));

        PacienteResponse response = pacienteService.findById(1L);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("John Silva", response.getNome());
        verify(pacienteRepository, times(1)).findById(1L);
    }

    @Test
    void testFindAll() {
        when(pacienteRepository.findAll()).thenReturn(List.of(paciente));

        List<PacienteResponse> response = pacienteService.findAll();

        assertNotNull(response);
        assertEquals(1, response.size());
        assertEquals("John Silva", response.get(0).getNome());
        verify(pacienteRepository, times(1)).findAll();
    }

    @Test
    void testDeletePaciente() {
        when(pacienteRepository.findById(1L)).thenReturn(Optional.of(paciente));
        doNothing().when(pacienteRepository).delete(paciente);

        pacienteService.delete(1L);

        verify(pacienteRepository, times(1)).findById(1L);
        verify(pacienteRepository, times(1)).delete(paciente);
    }

    @Test
    void testDeletePacienteNotFound() {
        when(pacienteRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> pacienteService.delete(99L));
        verify(pacienteRepository, times(1)).findById(99L);
        verify(pacienteRepository, never()).delete(any());
    }

    @Test
    void testFindByIdNotFound() {
        when(pacienteRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> pacienteService.findById(99L));
        verify(pacienteRepository, times(1)).findById(99L);
    }
}
