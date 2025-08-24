package com.bezkoder.springjwt.repository;


import com.bezkoder.springjwt.models.Apps;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppsRepository extends JpaRepository<Apps, Long> {}