package com.example.clinic.service;

import com.example.clinic.model.Address;
import com.example.clinic.model.Patient;
import com.example.clinic.repo.AddressRepository;
import com.example.clinic.repo.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PatientService {
    private final PatientRepository patientRepo;
    private final AddressRepository addressRepo;

    public PatientService(PatientRepository patientRepo, AddressRepository addressRepo) {
        this.patientRepo = patientRepo;
        this.addressRepo = addressRepo;
    }

    public Patient create(Patient p) { return patientRepo.save(p); }
    public Optional<Patient> findById(Long id) { return patientRepo.findById(id); }
    public List<Patient> findAll() { return patientRepo.findAll(); }
    public Patient update(Patient p) { return patientRepo.save(p); }
    public void delete(Long id) { patientRepo.deleteById(id); }

    public Address addAddress(Long patientId, Address a) {
        Patient p = patientRepo.findById(patientId).orElseThrow(() -> new IllegalArgumentException("Paciente não encontrado"));
        Address saved = addressRepo.save(a);
        p.getAddresses().add(saved);
        patientRepo.save(p);
        return saved;
    }

    public void removeAddressFromPatient(Long patientId, Long addressId) {
        Patient p = patientRepo.findById(patientId).orElseThrow(() -> new IllegalArgumentException("Paciente não encontrado"));
        p.getAddresses().removeIf(ad -> ad.getId().equals(addressId));
        patientRepo.save(p);
        addressRepo.deleteById(addressId);
    }
}
