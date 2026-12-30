package com.pec.service;

import com.pec.PatientResponse;
import com.pec.entity.Doctor;
import com.pec.entity.Patient;
import com.pec.repository.PatientRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional
public class PatientService {

    private final PatientRepository repository;

    public PatientService(PatientRepository repository) {
        this.repository = repository;
    }

    public PatientResponse save(PatientResponse request) {
        Patient patient = new Patient();
        patient.setPname(request.getPname());
        patient.setPage(request.getPage());

        if (request.getDoctors() != null) {
            for (DoctorResponse d : request.getDoctors()) {
                Doctor doctor = new Doctor();
                doctor.setDname(d.getDname());
                doctor.setSpecialization(d.getSpecialization());
                patient.getDoctors().add(doctor);
            }
        }
        return toResponse(repository.save(patient));
    }

    @Transactional(readOnly = true)
    public List<PatientResponse> findAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public PatientResponse findById(Long pid) {
        return toResponse(get(pid));
    }

    public void delete(Long pid) {
        repository.delete(get(pid));
    }

    private Patient get(Long pid) {
        return repository.findById(pid).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Patient not found: " + pid));
    }

    private PatientResponse toResponse(Patient patient) {
        PatientResponse response = new PatientResponse();
        response.setPid(patient.getPid());
        response.setPname(patient.getPname());
        response.setPage(patient.getPage());
        response.setDoctors(patient.getDoctors().stream().map(doctor -> {
            DoctorResponse d = new DoctorResponse();
            d.setDid(doctor.getDid());
            d.setDname(doctor.getDname());
            d.setSpecialization(doctor.getSpecialization());
            return d;
        }).toList());
        return response;
    }
}
