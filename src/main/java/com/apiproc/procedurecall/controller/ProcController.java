package com.apiproc.procedurecall.controller;

import com.apiproc.procedurecall.enity.Proc;
import com.apiproc.procedurecall.service.ProcService;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ProcController {
    @Autowired

    private ProcService procService;
    @GetMapping("/{companyId}")
    public ResponseEntity<List<Proc>> getProc(@PathVariable Long companyId){

        List<Proc> procs = procService.getPatientsByCompany(companyId);
        return ResponseEntity.ok().body(procs);
    }
}
