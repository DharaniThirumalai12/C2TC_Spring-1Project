package com.tnsif.certificateservice.repository;

import com.tnsif.certificateservice.entity.Certificate;
import org.springframework.data.jpa.repository.JpaRepository;


	public interface CertificateRepository extends JpaRepository<Certificate, Long> {
	    Certificate findByCertificateId(String certificateId);
	}