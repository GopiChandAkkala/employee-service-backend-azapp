package com.example.servicerequest.controller;

import com.example.servicerequest.model.ServiceRequest;
import com.example.servicerequest.model.ServiceRequestStatus;
import com.example.servicerequest.repo.ServiceRequestRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/requests")
@CrossOrigin(origins = "*")
public class ServiceRequestController {

    private final ServiceRequestRepository repository;

    public ServiceRequestController(ServiceRequestRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<ServiceRequest> getAll() {
        return repository.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ServiceRequest create(@Valid @RequestBody ServiceRequest request) {
        return repository.save(request);
    }

    @PatchMapping("/{id}/status")
    public ServiceRequest updateStatus(@PathVariable Long id, @RequestBody Map<String, String> payload) {
        ServiceRequest request = repository.findById(id)
                .orElseThrow(() -> new ServiceRequestNotFoundException(id));

        String statusValue = payload.get("status");
        if (statusValue == null || statusValue.isBlank()) {
            throw new InvalidServiceRequestStatusException("Status is required");
        }

        try {
            request.setStatus(ServiceRequestStatus.valueOf(statusValue.trim().toUpperCase()));
        } catch (IllegalArgumentException ex) {
            throw new InvalidServiceRequestStatusException("Unsupported status: " + statusValue);
        }

        return repository.save(request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            throw new ServiceRequestNotFoundException(id);
        }

        repository.deleteById(id);
    }

    @ResponseStatus(HttpStatus.NOT_FOUND)
    private static class ServiceRequestNotFoundException extends RuntimeException {
        ServiceRequestNotFoundException(Long id) {
            super("Service request not found: " + id);
        }
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    private static class InvalidServiceRequestStatusException extends RuntimeException {
        InvalidServiceRequestStatusException(String message) {
            super(message);
        }
    }
}
