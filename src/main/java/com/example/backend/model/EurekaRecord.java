package com.example.backend.model;

import jakarta.validation.constraints.Email;

import java.time.LocalDate;
import java.util.List;

public class EurekaRecord {
    String id;

    public EurekaRecord(String id, String name, Integer instanceCount) {
        this.id = id;
        this.name = name;
        this.instanceCount = instanceCount;
    }

    String name;
    Integer instanceCount;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getInstanceCount() {
        return instanceCount;
    }

    public void setInstanceCount(Integer instanceCount) {
        this.instanceCount = instanceCount;
    }
}