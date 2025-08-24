package com.bezkoder.springjwt.security.services;

import com.bezkoder.springjwt.models.Department;
import com.bezkoder.springjwt.repository.DepartmentRepository;
import com.bezkoder.springjwt.tenant.EnableTenantFilter;
import com.bezkoder.springjwt.tenant.TenantContext;
import jakarta.persistence.EntityManager;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class DepartmentService {
    @Autowired
    private DepartmentRepository departmentRepository;
    @Autowired
    private EntityManager entityManager;
    @EnableTenantFilter
    public List<Department> getAllDepartments() {
        Session session = entityManager.unwrap(Session.class);
        session.enableFilter("tenantFilter").setParameter("hospitalId", TenantContext.getCurrentTenant());



        System.out.println("giá trị tenant ++"+ TenantContext.getCurrentTenant() + " trong DepartmentService");
        return departmentRepository.findAll();
    }

    public Optional<Department> getDepartment(Long id) {
        return departmentRepository.findByIdAndHospitalId(id, TenantContext.getCurrentTenant());
    }

    public Department createDepartment(Department department) {
        department.setHospitalId(TenantContext.getCurrentTenant());
        return departmentRepository.save(department);
    }

    public Department updateDepartment(Long id, Department newDept) {
        Department dept = departmentRepository.findByIdAndHospitalId(id, TenantContext.getCurrentTenant())
                .orElseThrow(() -> new RuntimeException("Not found"));
        dept.setName(newDept.getName());
        return departmentRepository.save(dept);
    }

    public void deleteDepartment(Long id) {
        Department dept = departmentRepository.findByIdAndHospitalId(id, TenantContext.getCurrentTenant())
                .orElseThrow(() -> new RuntimeException("Not found"));
        departmentRepository.delete(dept);
    }
}