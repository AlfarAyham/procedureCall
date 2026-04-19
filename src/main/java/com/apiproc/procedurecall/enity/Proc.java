package com.apiproc.procedurecall.enity;

import lombok.Data;

import java.time.LocalDate;

@Data
public class Proc {

    private Long   patientId;
    private String admissionNo;
    private String firstName;
    private String lastName;
    private LocalDate birthDate;
    private String gender;
    private Long   companyId;
    private String patientCode;
}
