package com.tnsif.certificateservice.controller;



import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.tnsif.certificateservice.entity.Certificate;
import com.tnsif.certificateservice.service.CertificateService;

@RestController
@RequestMapping("/certificates")
public class CertificateController {

    private final CertificateService service;

    public CertificateController(CertificateService service) {
        this.service = service;
    }

    @PostMapping
    public Certificate createCertificate(@RequestBody Certificate certificate) {
        return service.saveCertificate(certificate);
    }

    @GetMapping("/{certificateId}")
    public Certificate getCertificate(@PathVariable String certificateId) {
        return service.getCertificateById(certificateId);
    }

    @GetMapping
    public List<Certificate> getAllCertificates() {
        return service.getAllCertificates();
    }
}