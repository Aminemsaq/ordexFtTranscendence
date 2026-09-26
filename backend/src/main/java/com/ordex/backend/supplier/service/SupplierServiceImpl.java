package com.ordex.backend.supplier.service;

import com.ordex.backend.common.entity.Supplier;
import com.ordex.backend.common.exception.ResourceNotFoundException;
import com.ordex.backend.common.repository.SupplierRepository;
import com.ordex.backend.supplier.api.dto.CreateSupplierRequest;
import com.ordex.backend.supplier.api.dto.SupplierResponse;
import com.ordex.backend.supplier.api.dto.UpdateSupplierRequest;

import lombok.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SupplierServiceImpl implements SupplierService {

    private final SupplierRepository supplierRepository;

    @Override
    public List<SupplierResponse> getSuppliers() {
        return supplierRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public SupplierResponse getSupplier(Long id) {

        Supplier supplier = supplierRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Supplier not found: " + id
                        )
                );

        return toResponse(supplier);
    }

    @Override
    public SupplierResponse createSupplier(
            CreateSupplierRequest request) {

        Supplier supplier = Supplier.builder()
        .name(request.getName())
        .build();

        Supplier savedSupplier = supplierRepository.save(supplier);

        return toResponse(savedSupplier);
    }

    @Override
    public SupplierResponse updateSupplier(
            Long id,
            UpdateSupplierRequest request) {

        Supplier supplier = supplierRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Supplier not found: " + id
                        )
                );

        supplier.setName(request.getName());

        Supplier savedSupplier = supplierRepository.save(supplier);

        return toResponse(savedSupplier);
    }

    @Override
    public void deleteSupplier(Long id) {

        Supplier supplier = supplierRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Supplier not found: " + id
                        )
                );

        supplierRepository.delete(supplier);
    }

    private SupplierResponse toResponse(Supplier supplier) {
        return SupplierResponse.builder()
                .id(supplier.getId())
                .name(supplier.getName())
                .build();
    }
}
