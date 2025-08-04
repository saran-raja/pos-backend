package com.pos.pos.service;

import com.pos.pos.dto.ProductImportDTO;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface ProductImportService {
    List<ProductImportDTO> parseExcelFile(MultipartFile file) throws IOException;
}
