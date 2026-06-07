package com.ems.repository;

import com.ems.entity.Payroll;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PayrollRepository
        extends JpaRepository<Payroll, Long> {
}