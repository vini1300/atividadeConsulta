package com.example.clinic.model;

public class Address {
    private Long id;
    private String state;
    private String city;
    private String street;
    private String number;
    private String cep;

    public Address() {}

    public Address(Long id, String state, String city, String street, String number, String cep) {
        this.id = id;
        this.state = state;
        this.city = city;
        this.street = street;
        this.number = number;
        this.cep = cep;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getStreet() { return street; }
    public void setStreet(String street) { this.street = street; }

    public String getNumber() { return number; }
    public void setNumber(String number) { this.number = number; }

    public String getCep() { return cep; }
    public void setCep(String cep) { this.cep = cep; }

    @Override
    public String toString() {
        return "Address{id="+id+", state='"+state+'\''+", city='"+city+'\''+", street='"+street+'\''+", number='"+number+'\''+", cep='"+cep+'\''+'}';
    }
}
