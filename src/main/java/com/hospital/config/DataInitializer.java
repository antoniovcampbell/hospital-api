package com.hospital.config;

import com.hospital.entity.Medico;
import com.hospital.entity.Paciente;
import com.hospital.repository.MedicoRepository;
import com.hospital.repository.PacienteRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.LocalDate;

@Component
public class DataInitializer implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    private final PacienteRepository pacienteRepository;
    private final MedicoRepository medicoRepository;

    public DataInitializer(PacienteRepository pacienteRepository, MedicoRepository medicoRepository) {
        this.pacienteRepository = pacienteRepository;
        this.medicoRepository = medicoRepository;
    }

    @Override
    public void run(String... args) {
        if (medicoRepository.count() == 0) {
            Medico cardiologista = new Medico("Dr. Carlos Cardiologista", "CRM-12345", "Cardiology");
            Medico ortopedista = new Medico("Dr. Ortopedista", "CRM-67890", "Orthopedics");
            medicoRepository.save(cardiologista);
            medicoRepository.save(ortopedista);
            log.info("Initial doctors inserted: {} and {}", cardiologista.getNome(), ortopedista.getNome());
        }

        if (pacienteRepository.count() == 0) {
            Paciente joao = new Paciente("John Silva", "12345678901", LocalDate.of(1985, 3, 15), "11999999999");
            Paciente maria = new Paciente("Mary Oliveira", "98765432100", LocalDate.of(1990, 7, 22), "11988888888");
            pacienteRepository.save(joao);
            pacienteRepository.save(maria);
            log.info("Initial patients inserted: {} and {}", joao.getNome(), maria.getNome());
        }
    }
}
