package com.bezkoder.springjwt.repository;

import com.bezkoder.springjwt.models.Workspace;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WorkspaceRepository extends JpaRepository<Workspace, Long> {
    Page<Workspace> findAllByTenant_TenantId(String tenantId, Pageable pageable);
}