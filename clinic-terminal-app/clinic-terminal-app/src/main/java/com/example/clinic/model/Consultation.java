package com.example.clinic.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Consultation {
    public enum Status { SCHEDULED, CONFIRMED, CANCELLED }

    private Long id;
    private LocalDateTime datetime;
    private Long patientId;
    private Status status = Status.SCHEDULED;

    public Consultation() {}

    public Consultation(Long id, LocalDateTime datetime, Long patientId) {
        this.id = id;
        this.datetime = datetime;
        this.patientId = patientId;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDateTime getDatetime() { return datetime; }
    public void setDatetime(LocalDateTime datetime) { this.datetime = datetime; }

    public Long getPatientId() { return patientId; }
    public void setPatientId(Long patientId) { this.patientId = patientId; }

    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    @Override
    public String toString() {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return "Consultation{id="+id+", datetime="+datetime.format(f)+", patientId="+patientId+", status="+status+"}";
    }
}
