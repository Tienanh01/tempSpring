package com.bezkoder.springjwt.Dto;

import lombok.Builder;
import lombok.Data;

import java.util.Date;
import java.util.Set;

@Data
@Builder
public class WorkspaceResponse {
    private Long id;
    private String name;
    private String description;
    private Date createDate;
    private Date updateDate;
    private String tenantId;

    private Long workspaceManageId;
    private Set<Long> appIds;
}