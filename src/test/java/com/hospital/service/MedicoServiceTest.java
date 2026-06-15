package com.hospital.service;

import com.hospital.dto.MedicoRequest;
import com.hospital.dto.MedicoResponse;
import com.hospital.entity.Medico;
import com.hospital.repository.MedicoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MedicoServiceTest {

    @Mock
    private MedicoRepository medicoRepository;

    @InjectMocks
    private MedicoService medicoService;

    private Medico medico;
    private MedicoRequest request;

    @BeforeEach
    void setUp() {
        medico = new Medico("Dr. Carlos Cardiologista", "CRM-12345", "Cardiology");
        medico.setId(1L);

        request = new MedicoRequest();
        request.setNome("Dr. Carlos Cardiologista");
        request.setCrm("CRM-12345");
        request.setEspecialidade("Cardiology");
    }

    @Test
    void testCreateMedico() {
        when(medicoRepository.save(any(Medico.class))).thenReturn(medico);

        MedicoResponse response = medicoService.create(request);

        assertNotNull(response);
        assertEquals("Dr. Carlos Cardiologista", response.getNome());
        assertEquals("CRM-12345", response.getCrm());
        assertEquals("Cardiology", response.getEspecialidade());
        verify(medicoRepository, times(1)).save(any(Medico.class));
    }

    @Test
    void testFindAll() {
        when(medicoRepository.findAll()).thenReturn(List.of(medico));

        List<MedicoResponse> response = medicoService.findAll();

        assertNotNull(response);
        assertEquals(1, response.size());
        assertEquals("Dr. Carlos Cardiologista", response.get(0).getNome());
        verify(medicoRepository, times(1)).findAll();
    }
}
