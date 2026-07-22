package com.deepak.sms.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.deepak.sms.entity.Enrollment;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

}
