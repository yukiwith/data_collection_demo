package org.example.data_collection_demo.controller;

import org.example.data_collection_demo.result.Result;
import org.example.data_collection_demo.service.ExcelImportService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.UnsupportedEncodingException;

@RestController
@RequestMapping("/excel")
public class ExcelImportController {
    private final ExcelImportService excelImportService;

    public ExcelImportController(ExcelImportService excelImportService) {
        this.excelImportService = excelImportService;
    }

    @GetMapping("/import")
    public Result importExcel(@RequestParam("path") String path) throws UnsupportedEncodingException {
        return excelImportService.importFromPath(path);
    }
}