package com.tnsif.shoppingmall.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tnsif.shoppingmall.certificate.Certificate;

public interface Repository extends JpaRepository<Certificate, Long> {
}