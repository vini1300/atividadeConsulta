package com.example.clinic.repo;

import com.example.clinic.model.Consultation;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class ConsultationRepository {
    private final Map<Long, Consultation> data = new LinkedHashMap<>();
    private long seq = 1L;

    public Consultation save(Consultation c) {
        if (c.getId() == null) c.setId(seq++);
        data.put(c.getId(), c);
        return c;
    }

    public Optional<Consultation> findById(Long id) { return Optional.ofNullable(data.get(id)); }

    public List<Consultation> findAll() { return new ArrayList<>(data.values()); }

    public void deleteById(Long id) { data.remove(id); }
}
