package com.deepak.sms.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.deepak.sms.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long> {

}
