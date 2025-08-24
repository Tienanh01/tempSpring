package com.bezkoder.springjwt.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.GenericGenerator;

import java.util.UUID;

@Entity
@Table(name = "gvn_tenants")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Tenant {

    @Id
    @GenericGenerator(name = "uuid", strategy = "org.hibernate.id.UUIDGenerator")
    @GeneratedValue(generator = "uuid")
    @Column(name = "tenant_id", nullable = false, updatable = false)
    private String tenantId;

    private String name;

    @Column(name = "address")
    private String address;

    @Column(name = "email")
    private String email;

    @Column(name = "phone")
    private Long phone;

    @Column(name = "groupAgency")
    private String groupAgency;

    @Column(name = "identifier")
    private String identifier;

    @Column(name = "is_active")
    private Boolean isActive;

    @Enumerated(EnumType.STRING)
    @Column(name = "db_type")
    private DbType dbType;

    @Column(name = "schema_name")
    private String schemaName;



    @Column(name = "db_name")
    private String dbName;
    @Column(name = "db_url")
    private String dbUrl;
    @Column(name = "db_user")
    private String dbUser;
    @Column(name = "db_pass")
    private String dbPassword;



    @Enumerated(EnumType.STRING)
    private Status status;

    public enum DbType {
        shared,
        separate
    }

    public enum Status {
        active,
        inactive
    }

    @PrePersist
    public void prePersist() {
        if (tenantId == null || tenantId.trim().isEmpty()) {
            tenantId = UUID.randomUUID().toString();
        }
    }
}
