package com.tnsif.certificateservice.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.tnsif.certificateservice.entity.Certificate;
import com.tnsif.certificateservice.repository.CertificateRepository;

@Service
public class CertificateService {

    private final CertificateRepository repo;

    public CertificateService(CertificateRepository repo) {
        this.repo = repo;
    }

    public Certificate saveCertificate(Certificate cert) {
        return repo.save(cert);
    }

    public Certificate getCertificateById(String certificateId) {
        return repo.findByCertificateId(certificateId);
    }

    public List<Certificate> getAllCertificates() {
        return repo.findAll();
    }
}