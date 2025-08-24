package com.bezkoder.springjwt.controllers;


import com.bezkoder.springjwt.Dto.WorkspaceRequest;
import com.bezkoder.springjwt.Dto.WorkspaceResponse;
import com.bezkoder.springjwt.service.WorkspaceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/workspaces")
@RequiredArgsConstructor
public class WorkspaceController {

    private final WorkspaceService workspaceService;

    @GetMapping
    public Page<WorkspaceResponse> list(
            @RequestParam(required = false) String tenantId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        return workspaceService.list(tenantId, pageable);
    }

    @GetMapping("/{id}")
    public WorkspaceResponse get(@PathVariable Long id) {
        return workspaceService.getById(id);
    }

    @PostMapping
    public WorkspaceResponse create(@Valid @RequestBody WorkspaceRequest req) {
        return workspaceService.create(req);
    }

    @PutMapping("/{id}")
    public WorkspaceResponse update(@PathVariable Long id, @Valid @RequestBody WorkspaceRequest req) {
        return workspaceService.update(id, req);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        workspaceService.delete(id);
    }

    // Gắn/bỏ apps
    @PostMapping("/{id}/apps")
    public WorkspaceResponse addApps(@PathVariable Long id, @RequestBody Set<Long> appIds) {
        return workspaceService.addApps(id, appIds);
    }

    @DeleteMapping("/{id}/apps")
    public WorkspaceResponse removeApps(@PathVariable Long id, @RequestBody Set<Long> appIds) {
        return workspaceService.removeApps(id, appIds);
    }

}
