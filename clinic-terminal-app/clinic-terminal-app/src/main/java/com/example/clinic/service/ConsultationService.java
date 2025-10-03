package com.example.clinic.service;

import com.example.clinic.model.Consultation;
import com.example.clinic.repo.ConsultationRepository;
import com.example.clinic.repo.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ConsultationService {
    private final ConsultationRepository repo;
    private final PatientRepository patientRepo;

    public ConsultationService(ConsultationRepository repo, PatientRepository patientRepo) {
        this.repo = repo;
        this.patientRepo = patientRepo;
    }

    public Consultation create(Consultation c) {
        if (!patientRepo.findById(c.getPatientId()).isPresent()) throw new IllegalArgumentException("Paciente não encontrado");
        return repo.save(c);
    }

    public Optional<Consultation> findById(Long id) { return repo.findById(id); }
    public List<Consultation> findAll() { return repo.findAll(); }
    public Consultation update(Consultation c) { return repo.save(c); }
    public void delete(Long id) { repo.deleteById(id); }
}
