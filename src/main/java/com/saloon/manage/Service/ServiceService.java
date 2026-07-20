package com.saloon.manage.Service;

import java.util.List;
import java.util.Optional;

import com.saloon.manage.Entity.SaloonService;

public interface ServiceService {

    SaloonService addService(SaloonService service);

    Optional<SaloonService> getServiceById(Long id);

    List<SaloonService> getAllServices();

    List<SaloonService> getActiveServices();

    List<SaloonService> getServicesByName(String name);

    List<SaloonService> getServicesByMaxPrice(Double price);

    SaloonService updateService(Long id, SaloonService service);

    void deleteService(Long id);
}