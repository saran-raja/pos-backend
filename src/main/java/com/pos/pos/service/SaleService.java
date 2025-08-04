package com.pos.pos.service;

import com.pos.pos.payload.request.SaleRequest;
import com.pos.pos.payload.response.CustomResponse;
import org.springframework.stereotype.Service;

@Service
public interface SaleService {
    CustomResponse<Void> createSale(SaleRequest saleRequest);

}
