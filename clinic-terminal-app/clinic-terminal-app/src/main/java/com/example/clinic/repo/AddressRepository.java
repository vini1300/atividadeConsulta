package com.example.clinic.repo;

import com.example.clinic.model.Address;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class AddressRepository {
    private final Map<Long, Address> data = new LinkedHashMap<>();
    private long seq = 1L;

    public Address save(Address a) {
        if (a.getId() == null) a.setId(seq++);
        data.put(a.getId(), a);
        return a;
    }

    public Optional<Address> findById(Long id) { return Optional.ofNullable(data.get(id)); }

    public List<Address> findAll() { return new ArrayList<>(data.values()); }

    public void deleteById(Long id) { data.remove(id); }
}
