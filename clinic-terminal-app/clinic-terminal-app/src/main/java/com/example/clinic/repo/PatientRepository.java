package com.example.clinic.repo;

import com.example.clinic.model.Patient;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class PatientRepository {
    private final Map<Long, Patient> data = new LinkedHashMap<>();
    private long seq = 1L;

    public Patient save(Patient p) {
        if (p.getId() == null) p.setId(seq++);
        data.put(p.getId(), p);
        return p;
    }

    public Optional<Patient> findById(Long id) { return Optional.ofNullable(data.get(id)); }

    public List<Patient> findAll() { return new ArrayList<>(data.values()); }

    public void deleteById(Long id) { data.remove(id); }
}
