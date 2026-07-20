package com.saloon.manage.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.saloon.manage.Entity.SaloonService;

public interface ServiceRepository extends JpaRepository<SaloonService, Long> {
    List<SaloonService> findByName(String name);

    List<SaloonService> findByIsActive(Boolean isActive);

    List<SaloonService> findByPriceLessThanEqual(Double price);
}