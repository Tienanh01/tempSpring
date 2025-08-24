package com.bezkoder.springjwt.repository;

import com.bezkoder.springjwt.models.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
    // JPA query (auto filter nếu dùng Hibernate Filter)
    List<Department> findByHospitalId(Long hospitalId);

    // Native query, luôn truyền hospitalId vào!
    @Query(value = "SELECT * FROM departments WHERE hospital_id = :hospitalId", nativeQuery = true)
    List<Department> findAllByHospitalId(@Param("hospitalId") Long hospitalId);
@Query(value = "SELECT * FROM departments", nativeQuery = true)
    List<Department> findAll1();
    @Query(value = "SELECT * FROM departments WHERE id = :id AND hospital_id = :hospitalId", nativeQuery = true)
    Optional<Department> findByIdAndHospitalId(@Param("id") Long id, @Param("hospitalId") Long hospitalId);
}