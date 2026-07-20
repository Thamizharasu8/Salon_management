package com.saloon.manage.Service.Impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.saloon.manage.Service.*;
import com.saloon.manage.Entity.SaloonService;
import com.saloon.manage.Repository.ServiceRepository;

@Service
public class ServiceServiceImpl implements ServiceService {

    @Autowired
    private ServiceRepository serviceRepository;

    @Override
    public SaloonService addService(SaloonService service) {
        return serviceRepository.save(service);
    }

    @Override
    public Optional<SaloonService> getServiceById(Long id) {
        return serviceRepository.findById(id);
    }

    @Override
    public List<SaloonService> getAllServices() {
        return serviceRepository.findAll();
    }

    @Override
    public List<SaloonService> getActiveServices() {
        return serviceRepository.findByIsActive(true);
    }

    @Override
    public List<SaloonService> getServicesByName(String name) {
        return serviceRepository.findByName(name);
    }

    @Override
    public List<SaloonService> getServicesByMaxPrice(Double price) {
        return serviceRepository.findByPriceLessThanEqual(price);
    }

    @Override
    public SaloonService updateService(Long id, SaloonService service) {
        service.setId(id);
        return serviceRepository.save(service);
    }

    @Override
    public void deleteService(Long id) {
        serviceRepository.deleteById(id);
    }
}