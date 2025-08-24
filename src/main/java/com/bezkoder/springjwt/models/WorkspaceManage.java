package com.bezkoder.springjwt.models;


import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.Filter;
import org.hibernate.annotations.FilterDef;
import org.hibernate.annotations.ParamDef;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "gvn_workspace_manage")
@Data
//@FilterDef(name = "tenantFilter", parameters = @ParamDef(name = "tenantId", type = "string"))
//@Filter(name = "tenantFilter", condition = "tenant_id = :tenantId")
public class WorkspaceManage implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    // ---- Apps (join: gvn_workspace_manage_apps)
    @JsonIgnore
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "gvn_workspace_manage_apps",
            joinColumns = @JoinColumn(name = "workspace_manage_id"),
            inverseJoinColumns = @JoinColumn(name = "app_id")
    )
    private Set<Apps> apps = new HashSet<>();


    @JsonIgnore
    @OneToOne(mappedBy = "workspaceManage")
    @JsonBackReference
    private Workspace workspace;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tenant_id")
    @JsonIgnore
    private Tenant tenant;
}

