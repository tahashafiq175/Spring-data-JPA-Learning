package com.SpringJpaOne.repository;

import com.SpringJpaOne.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Address,Integer> {
}
