package com.example.backend.model;

import jakarta.validation.constraints.Email;

import java.time.LocalDate;
import java.util.List;

public class EurekaRecord {

    private String id;

    private String name;

    private List<String> status;

    public EurekaRecord(String i, String k) {
        id = i;
        name = k;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<String> getStatus() {
        return status;
    }

    public void setStatus(List<String> status) {
        this.status = status;
    }
}
