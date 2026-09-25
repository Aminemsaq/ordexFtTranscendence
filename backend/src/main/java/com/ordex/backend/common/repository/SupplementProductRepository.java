package com.ordex.backend.common.repository;

import com.ordex.backend.common.entity.SupplementProduct;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SupplementProductRepository extends JpaRepository<SupplementProduct, Long> {
    List<SupplementProduct> findByProductIdAndStatus(Long productId, Boolean status);
    List<SupplementProduct> findBySupplementId(Long supplementId);
}
