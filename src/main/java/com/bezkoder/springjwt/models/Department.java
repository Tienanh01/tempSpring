package com.bezkoder.springjwt.models;

import jakarta.persistence.*;
import org.hibernate.annotations.Filter;
import org.hibernate.annotations.Filters;
import org.hibernate.annotations.FilterDef;
import org.hibernate.annotations.ParamDef;

import org.hibernate.annotations.Filter;
import org.hibernate.annotations.FilterDef;
import org.hibernate.annotations.ParamDef;

@FilterDef(name = "tenantFilter", parameters = @ParamDef(name = "hospitalId", type = Long.class))
@Filter(name = "tenantFilter", condition = "hospital_id = :hospitalId")

@Entity
@Table(name = "departments", uniqueConstraints = @UniqueConstraint(columnNames = {"name", "hospital_id"}))
// fix 2 dòng bên dưới đi

public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(name = "hospital_id", nullable = false)
    private Long hospitalId; // tenant key

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getHospitalId() {
        return hospitalId;
    }

    public void setHospitalId(Long hospitalId) {
        this.hospitalId = hospitalId;
    }
}
