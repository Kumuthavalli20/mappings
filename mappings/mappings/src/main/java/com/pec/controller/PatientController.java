package com.pec.controller;

import com.pec.PatientResponse;
import com.pec.service.PatientService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patients")
public class PatientController {

    private final PatientService service;

    public PatientController(PatientService service) {
        this.service = service;
    }

    @PostMapping
    public PatientResponse save(@RequestBody PatientResponse request) {
        return service.save(request);
    }

    @GetMapping
    public List<PatientResponse> findAll() {
        return service.findAll();
    }

    @GetMapping("/{pid}")
    public PatientResponse findById(@PathVariable Long pid) {
        return service.findById(pid);
    }

    @DeleteMapping("/{pid}")
    public void delete(@PathVariable Long pid) {
        service.delete(pid);
    }
}
