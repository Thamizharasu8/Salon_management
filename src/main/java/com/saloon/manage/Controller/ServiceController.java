package com.saloon.manage.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.saloon.manage.Entity.SaloonService;
import com.saloon.manage.Service.Impl.ServiceServiceImpl;

@RestController
@RequestMapping("/api/services")
public class ServiceController {

    @Autowired
    private ServiceServiceImpl serviceService;

    // Add service
    @PostMapping("/add")
    public ResponseEntity<SaloonService> addService(@RequestBody SaloonService service) {
        SaloonService saved = serviceService.addService(service);
        return ResponseEntity.ok(saved);
    }

    // Get service by id
    @GetMapping("/{id}")
    public ResponseEntity<SaloonService> getServiceById(@PathVariable Long id) {
        Optional<SaloonService> service = serviceService.getServiceById(id);
        return service.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Get all services
    @GetMapping("/all")
    public ResponseEntity<List<SaloonService>> getAllServices() {
        List<SaloonService> services = serviceService.getAllServices();
        return ResponseEntity.ok(services);
    }

    // Get active services
    @GetMapping("/active")
    public ResponseEntity<List<SaloonService>> getActiveServices() {
        List<SaloonService> services = serviceService.getActiveServices();
        return ResponseEntity.ok(services);
    }

    // Get services by name
    @GetMapping("/name/{name}")
    public ResponseEntity<List<SaloonService>> getServicesByName(@PathVariable String name) {
        List<SaloonService> services = serviceService.getServicesByName(name);
        return ResponseEntity.ok(services);
    }

    // Get services by max price
    @GetMapping("/price/{price}")
    public ResponseEntity<List<SaloonService>> getServicesByMaxPrice(@PathVariable Double price) {
        List<SaloonService> services = serviceService.getServicesByMaxPrice(price);
        return ResponseEntity.ok(services);
    }

    // Update service
    @PutMapping("/update/{id}")
    public ResponseEntity<SaloonService> updateService(@PathVariable Long id, @RequestBody SaloonService service) {
        SaloonService updated = serviceService.updateService(id, service);
        return ResponseEntity.ok(updated);
    }

    // Delete service
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteService(@PathVariable Long id) {
        serviceService.deleteService(id);
        return ResponseEntity.ok("Service deleted successfully");
    }
}