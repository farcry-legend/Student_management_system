package com.deepak.sms.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.deepak.sms.entity.Address;

public interface AddressRepository extends JpaRepository<Address, Long> {

}
