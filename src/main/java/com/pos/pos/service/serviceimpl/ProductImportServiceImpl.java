package com.pos.pos.service.serviceimpl;

import com.pos.pos.dto.ProductImportDTO;
import com.pos.pos.service.ProductImportService;
import com.pos.pos.utility.ConvertCellValueAsString;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProductImportServiceImpl implements ProductImportService {
    // private final ConvertCellValueAsString convertCellValueAsString;
    @Override
    public List<ProductImportDTO> parseExcelFile(MultipartFile file) throws IOException {
        List<ProductImportDTO> products = new ArrayList<>();
        Workbook workbook = new XSSFWorkbook(file.getInputStream());
        Sheet sheet = workbook.getSheetAt(0);

        for (int i = 1; i <= sheet.getLastRowNum(); i++) { // skip header
            Row row = sheet.getRow(i);
            if (row == null) continue;
//            String name = ConvertCellValueAsString.getCellValueAsString(row.getCell(0));

            String name = ConvertCellValueAsString.getCellValueAsString(row.getCell(0));
            String description = ConvertCellValueAsString.getCellValueAsString(row.getCell(1));
            String brand = ConvertCellValueAsString.getCellValueAsString(row.getCell(2));
            String category = ConvertCellValueAsString.getCellValueAsString(row.getCell(3));
            double price = Double.parseDouble(ConvertCellValueAsString.getCellValueAsString(row.getCell(4)).replaceAll("[^\\d.]", ""));
            String unit = ConvertCellValueAsString.getCellValueAsString(row.getCell(5));

            products.add(new ProductImportDTO(name, description, brand, category, price, unit));
        }

        workbook.close();
        return products;
    }

}
