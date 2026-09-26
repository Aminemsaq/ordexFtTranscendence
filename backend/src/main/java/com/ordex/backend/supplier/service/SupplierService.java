package com.ordex.backend.supplier.service;

import com.ordex.backend.supplier.api.dto.CreateSupplierRequest;
import com.ordex.backend.supplier.api.dto.SupplierResponse;
import com.ordex.backend.supplier.api.dto.UpdateSupplierRequest;

import java.util.List;

public interface SupplierService {
    List<SupplierResponse> getSuppliers();
    SupplierResponse getSupplier(Long id);
    SupplierResponse createSupplier(CreateSupplierRequest request);
    SupplierResponse updateSupplier(Long id, UpdateSupplierRequest request);
    void deleteSupplier(Long id);
}
