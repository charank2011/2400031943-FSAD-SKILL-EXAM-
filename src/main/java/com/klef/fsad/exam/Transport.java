package com.klef.fsad.exam;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.time.LocalDate;

@Entity
public class Transport {

    @Id
    private String transportId;

    private String name;

    private LocalDate date;

    private String status;

    private String type;

    public Transport() {}

    public Transport(String transportId, String name, LocalDate date, String status, String type) {
        this.transportId = transportId;
        this.name = name;
        this.date = date;
        this.status = status;
        this.type = type;
    }

    public String getTransportId() { return transportId; }
    public void setTransportId(String transportId) { this.transportId = transportId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
}