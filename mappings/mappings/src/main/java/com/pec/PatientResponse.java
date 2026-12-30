package com.pec;

import com.pec.service.DoctorResponse;
import lombok.Data;

import java.util.List;

@Data
public class PatientResponse {
    private Long pid;
    private String pname;
    private int page;
    private List<DoctorResponse> doctors;
}
