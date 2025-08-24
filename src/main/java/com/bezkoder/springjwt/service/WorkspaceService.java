package com.bezkoder.springjwt.service;


import com.bezkoder.springjwt.Dto.WorkspaceRequest;
import com.bezkoder.springjwt.Dto.WorkspaceResponse;
import com.bezkoder.springjwt.models.Apps;
import com.bezkoder.springjwt.models.Tenant;
import com.bezkoder.springjwt.models.Workspace;
import com.bezkoder.springjwt.models.WorkspaceManage;
import com.bezkoder.springjwt.repository.AppsRepository;
import com.bezkoder.springjwt.repository.TenantRepository;
import com.bezkoder.springjwt.repository.WorkspaceManageRepository;
import com.bezkoder.springjwt.repository.WorkspaceRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WorkspaceService {

    private final WorkspaceRepository workspaceRepo;
    private final WorkspaceManageRepository manageRepo;
    private final TenantRepository tenantRepo;
    private final AppsRepository appsRepo;

    @Transactional(readOnly = true)
    public Page<WorkspaceResponse> list(String tenantId, Pageable pageable) {
        Page<Workspace> page = (tenantId == null || tenantId.isBlank())
                ? workspaceRepo.findAll(pageable)
                : workspaceRepo.findAllByTenant_TenantId(tenantId, pageable);

        return page.map(this::toResponse);
    }

    @Transactional(readOnly = true)
    public WorkspaceResponse getById(Long id) {
        Workspace ws = workspaceRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Workspace not found: " + id));
        return toResponse(ws);
    }

    @Transactional
    public WorkspaceResponse create(WorkspaceRequest req) {
//            Tenant tenant = tenantRepo.findById(req.getTenantId())
//                .orElseThrow(() -> new EntityNotFoundException("Tenant not found: " + req.getTenantId()));

        // Tạo WorkspaceManage rỗng
        WorkspaceManage wm = new WorkspaceManage();
//        wm.setTenant(tenant);
        wm = manageRepo.save(wm);

        // Liên kết apps nếu có
        if (req.getAppIds() != null && !req.getAppIds().isEmpty()) {
            Set<Apps> apps = new HashSet<>(appsRepo.findAllById(req.getAppIds()));
            wm.getApps().addAll(apps);
        }

        Workspace ws = new Workspace();
        ws.setName(req.getName());
        ws.setDescription(req.getDescription());
        ws.setCreateDate(new Date());
        ws.setUpdateDate(new Date());
        ws.setWorkspaceManage(wm);
//        ws.setTenant(tenant);

        ws = workspaceRepo.save(ws);
        return toResponse(ws);
    }

    @Transactional
    public WorkspaceResponse update(Long id, WorkspaceRequest req) {
        Workspace ws = workspaceRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Workspace not found: " + id));

        // Nếu muốn đổi tenant
        if (req.getTenantId() != null && !req.getTenantId().isBlank()
                && (ws.getTenant() == null || !req.getTenantId().equals(ws.getTenant().getTenantId()))) {
            Tenant tenant = tenantRepo.findById(req.getTenantId())
                    .orElseThrow(() -> new EntityNotFoundException("Tenant not found: " + req.getTenantId()));
            ws.setTenant(tenant);
            if (ws.getWorkspaceManage() != null) {
                ws.getWorkspaceManage().setTenant(tenant);
            }
        }

        if (req.getName() != null) ws.setName(req.getName());
        if (req.getDescription() != null) ws.setDescription(req.getDescription());
        ws.setUpdateDate(new Date());

        // cập nhật apps nếu truyền lên
        if (req.getAppIds() != null) {
            WorkspaceManage wm = ws.getWorkspaceManage();
            if (wm == null) {
                wm = new WorkspaceManage();
                wm.setTenant(ws.getTenant());
                wm = manageRepo.save(wm);
                ws.setWorkspaceManage(wm);
            }
            wm.getApps().clear();
            Set<Apps> apps = new HashSet<>(appsRepo.findAllById(req.getAppIds()));
            wm.getApps().addAll(apps);
        }

        return toResponse(ws);
    }

    @Transactional
    public void delete(Long id) {
        Workspace ws = workspaceRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Workspace not found: " + id));
        workspaceRepo.delete(ws); // orphanRemoval=true sẽ xóa luôn WorkspaceManage liên kết
    }

    // Thao tác riêng: gắn/bỏ app
    @Transactional
    public WorkspaceResponse addApps(Long workspaceId, Set<Long> appIds) {
        Workspace ws = workspaceRepo.findById(workspaceId)
                .orElseThrow(() -> new EntityNotFoundException("Workspace not found: " + workspaceId));
        WorkspaceManage wm = ws.getWorkspaceManage();
        if (wm == null) {
            wm = new WorkspaceManage();
            wm.setTenant(ws.getTenant());
            wm = manageRepo.save(wm);
            ws.setWorkspaceManage(wm);
        }
        Set<Apps> apps = new HashSet<>(appsRepo.findAllById(appIds));
        wm.getApps().addAll(apps);
        return toResponse(ws);
    }

    @Transactional
    public WorkspaceResponse removeApps(Long workspaceId, Set<Long> appIds) {
        Workspace ws = workspaceRepo.findById(workspaceId)
                .orElseThrow(() -> new EntityNotFoundException("Workspace not found: " + workspaceId));
        WorkspaceManage wm = ws.getWorkspaceManage();
        if (wm != null && appIds != null) {
            wm.getApps().removeIf(a -> appIds.contains(a.getId()));
        }
        return toResponse(ws);
    }

    private WorkspaceResponse toResponse(Workspace ws) {
        Long manageId = ws.getWorkspaceManage() != null ? ws.getWorkspaceManage().getId() : null;
        Set<Long> appIds = (ws.getWorkspaceManage() != null)
                ? ws.getWorkspaceManage().getApps().stream().map(Apps::getId).collect(Collectors.toSet())
                : Set.of();

        return WorkspaceResponse.builder()
                .id(ws.getId())
                .name(ws.getName())
                .description(ws.getDescription())
                .createDate(ws.getCreateDate())
                .updateDate(ws.getUpdateDate())
                .tenantId(ws.getTenant() != null ? ws.getTenant().getTenantId() : null)
                .workspaceManageId(manageId)
                .appIds(appIds)
                .build();
    }
}