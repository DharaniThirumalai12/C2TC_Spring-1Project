package com.tnsif.shoppingmall.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.tnsif.shoppingmall.certificate.Certificate;
import com.tnsif.shoppingmall.service.CertificateService;

@RestController
@RequestMapping("/certificates")
public class Controller {

    @Autowired
    private CertificateService service;

    // Get all certificates
    @GetMapping
    public List<Certificate> getAllCertificates() {
        return service.getAllCertificates();
    }

    // Add a new certificate
    @PostMapping
    public Certificate addCertificate(@RequestBody Certificate certificate) {
        return service.saveCertificate(certificate);
    }
}