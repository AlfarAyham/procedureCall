package com.apiproc.procedurecall.service;

import com.apiproc.procedurecall.enity.Proc;
import com.apiproc.procedurecall.repository.ProcRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class ProcService {
    @Autowired
    private ProcRepository procRepository;

    public List<Proc> getPatientsByCompany(Long companyId) {
        return procRepository.listPatients(companyId);

    }
}
