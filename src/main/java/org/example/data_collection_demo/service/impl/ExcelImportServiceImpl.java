package org.example.data_collection_demo.service.impl;

import org.example.data_collection_demo.entity.PdmDesignEntity;
import org.example.data_collection_demo.entity.QdpProductEntity;
import org.example.data_collection_demo.enums.ExcelTemplateEnum;
import org.example.data_collection_demo.repository.PdmDesignRepository;
import org.example.data_collection_demo.repository.QdpProductRepository;
import org.example.data_collection_demo.result.Result;
import org.example.data_collection_demo.result.ResultEnum;
import org.example.data_collection_demo.service.ExcelImportService;
import org.example.data_collection_demo.utils.ExcelHeaderMappingUtil;
import org.example.data_collection_demo.utils.ExcelParseUtils;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import java.util.Map;

@Service
public class ExcelImportServiceImpl implements ExcelImportService {
    private final QdpProductRepository qdpProductRepository;
    private final PdmDesignRepository pdmDesignRepository;

    public ExcelImportServiceImpl(QdpProductRepository qdpProductRepository, PdmDesignRepository pdmDesignRepository) {
        this.qdpProductRepository = qdpProductRepository;
        this.pdmDesignRepository = pdmDesignRepository;
    }

    @Override
    public Result importFromPath(String path) {
        if (path == null || path.isBlank()) {
            throw new IllegalArgumentException("路径不能为空");
        }
        Path filePath = Path.of(path.trim());
        if (!Files.exists(filePath)) {
            throw new IllegalArgumentException("文件不存在: " + filePath);
        }
        String fileName = filePath.getFileName().toString();
        String normalized = fileName.toLowerCase(Locale.ROOT);
        try (InputStream inputStream = Files.newInputStream(filePath)) {
            if (normalized.contains("qdp")) {
                Map<String, String> headerToField = ExcelHeaderMappingUtil.getHeaderToFieldMapping(ExcelTemplateEnum.QDP_PRODUCT);
                List<QdpProductEntity> entities = ExcelParseUtils.readQdpProducts(inputStream, headerToField);
                qdpProductRepository.saveAll(entities);
                return Result.success(ResultEnum.SUCCESS);
            }
            if (normalized.contains("pdm")) {
                Map<String, String> headerToField = ExcelHeaderMappingUtil.getHeaderToFieldMapping(ExcelTemplateEnum.PDM_DESIGN);
                List<PdmDesignEntity> entities = ExcelParseUtils.readPdmDesigns(inputStream, headerToField);
                pdmDesignRepository.saveAll(entities);
                return Result.success(ResultEnum.SUCCESS);
            }
        } catch (IOException ex) {
            throw new IllegalStateException("读取文件失败: " + fileName, ex);
        }
        throw new IllegalArgumentException("无法识别的文件类型: " + fileName);
    }
}
