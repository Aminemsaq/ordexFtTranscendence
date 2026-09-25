package com.ordex.backend.common.repository;

import com.ordex.backend.common.entity.OrderItemSupplement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderItemSupplementRepository extends JpaRepository<OrderItemSupplement, Long> {
    List<OrderItemSupplement> findByOrderItemId(Long orderItemId);
}
