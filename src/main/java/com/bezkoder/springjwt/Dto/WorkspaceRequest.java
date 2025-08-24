package com.bezkoder.springjwt.Dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.Date;
import java.util.Set;

@Data
public class WorkspaceRequest {
    @NotBlank
    private String name;
    private String description;

    @NotNull
    private String tenantId;         // Bắt buộc chỉ định tenant

    // Tạo mới WorkspaceManage rỗng hay liên kết Apps ngay
    private Set<Long> appIds;        // danh sách app muốn gắn vào workspace
}