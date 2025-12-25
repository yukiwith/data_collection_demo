package org.example.data_collection_demo.service;

import org.example.data_collection_demo.result.Result;

public interface ExcelImportService {
    Result importFromPath(String path);
}