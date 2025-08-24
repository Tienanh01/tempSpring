package com.bezkoder.springjwt.repository;

import com.bezkoder.springjwt.models.WorkspaceManage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkspaceManageRepository extends JpaRepository<WorkspaceManage, Long> {}