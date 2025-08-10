package com.tnsif.shoppingmall.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.tnsif.shoppingmall.certificate.Certificate;
import com.tnsif.shoppingmall.repository.Repository;

@Service
public class CertificateService {

    @Autowired
    private Repository repo;

    public List<Certificate> getAllCertificates() {
        return repo.findAll();
    }

    public Certificate saveCertificate(Certificate certificate) {
        return repo.save(certificate);
    }
}