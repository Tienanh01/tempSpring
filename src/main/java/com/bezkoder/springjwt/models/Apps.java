package com.bezkoder.springjwt.models;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.Filter;
import org.hibernate.annotations.FilterDef;
import org.hibernate.annotations.ParamDef;

import java.io.Serializable;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "gvn_apps")
@Data
//@FilterDef(name = "tenantFilter", parameters = @ParamDef(name = "tenantId", type = "string"))
//@Filter(name = "tenantFilter", condition = "tenant_id = :tenantId")
public class Apps implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id")
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "decscreption")
    private String decscreption;

    @Column(name = "dateCreated")
    private Date dateCreated;

    @Column(name = "dateModified")
    private Date dateModified;

    @Column(name = "type", nullable = false, columnDefinition = "varchar(50) default 'App'")
    private String type = "App";


    @ManyToMany(mappedBy = "apps", fetch = FetchType.LAZY)
    @JsonIgnore
    private Set<WorkspaceManage> workspaceManages = new HashSet<>();


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tenant_id")
    @JsonIgnore
    private Tenant tenant;
}
