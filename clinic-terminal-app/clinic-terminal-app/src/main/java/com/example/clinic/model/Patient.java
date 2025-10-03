package com.example.clinic.model;

import java.util.ArrayList;
import java.util.List;

public class Patient {
    private Long id;
    private String name;
    private String cpf;
    private String email;
    private String phone;
    private List<Address> addresses = new ArrayList<>();

    public Patient() {}

    public Patient(Long id, String name, String cpf, String email, String phone) {
        this.id = id;
        this.name = name;
        this.cpf = cpf;
        this.email = email;
        this.phone = phone;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public List<Address> getAddresses() { return addresses; }
    public void setAddresses(List<Address> addresses) { this.addresses = addresses; }

    @Override
    public String toString() {
        return "Patient{id="+id+", name='"+name+'\''+", cpf='"+cpf+'\''+", email='"+email+'\''+", phone='"+phone+'\''+" , addresses="+addresses+"}";
    }
}
