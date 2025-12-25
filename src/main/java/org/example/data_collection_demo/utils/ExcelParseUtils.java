package org.example.data_collection_demo.utils;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import org.example.data_collection_demo.entity.PdmDesignEntity;
import org.example.data_collection_demo.entity.QdpProductEntity;

import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ExcelParseUtils {

    private static final DateTimeFormatter[] DATETIME_FORMATTERS = new DateTimeFormatter[]{
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"),
            DateTimeFormatter.ofPattern("yyyy-MM-dd H:mm:ss"),
            DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss"),
            DateTimeFormatter.ISO_LOCAL_DATE_TIME
    };

    private ExcelParseUtils() {
    }

    public static List<QdpProductEntity> readQdpProducts(InputStream inputStream, Map<String, String> headerToField) {
        return read(inputStream, QdpProductEntity.class, headerToField);
    }

    public static List<PdmDesignEntity> readPdmDesigns(InputStream inputStream, Map<String, String> headerToField) {
        return read(inputStream, PdmDesignEntity.class, headerToField);
    }

    /**
     * @return List<T>
     * @description 读取excel文件，并转换为指定类型的对象列表
     * @author dev_lh
     * @time 2025/12/25 09:43
     */
    public static <T> List<T> read(InputStream inputStream, Class<T> targetClass, Map<String, String> headerToField) {
        if (headerToField == null) {
            throw new IllegalArgumentException("Header mapping is required.");
        }
        List<T> results = new ArrayList<>();
        Map<Integer, String> indexToField = new HashMap<>();

        AnalysisEventListener<Map<Integer, String>> listener = new AnalysisEventListener<>() {
            // 转换表头为属性名
            @Override
            public void invokeHeadMap(Map<Integer, String> headMap, AnalysisContext context) {
                indexToField.clear();
                for (Map.Entry<Integer, String> entry : headMap.entrySet()) {
                    String header = entry.getValue();
                    if (header == null) {
                        continue;
                    }
                    String fieldName = headerToField.get(header.trim().replaceAll("▲", ""));
                    if (fieldName != null && !fieldName.isBlank()) {
                        indexToField.put(entry.getKey(), fieldName);
                    }
                }
            }
            // 转化为对象
            @Override
            public void invoke(Map<Integer, String> data, AnalysisContext context) {
                T instance = newInstance(targetClass);
                for (Map.Entry<Integer, String> cell : data.entrySet()) {
                    String fieldName = indexToField.get(cell.getKey());
                    if (fieldName == null) {
                        continue;
                    }
                    String value = cell.getValue();
                    if (value == null || value.isBlank()) {
                        continue;
                    }
                    setFieldValue(instance, targetClass, fieldName, value.trim());
                }
                results.add(instance);
            }

            @Override
            public void doAfterAllAnalysed(AnalysisContext context) {
            }
        };

        EasyExcel.read(inputStream)
                .headRowNumber(1)
                .sheet()
                .registerReadListener(listener)
                .doRead();

        return results;
    }

    /**
     * @return T
     * @description 创建对象实例
     * @author dev_lh
     * @time 2025/12/25 09:43
     */
    private static <T> T newInstance(Class<T> targetClass) {
        try {
            Constructor<T> constructor = targetClass.getDeclaredConstructor();
            constructor.setAccessible(true);
            return constructor.newInstance();
        } catch (Exception ex) {
            throw new IllegalStateException("Failed to create instance for " + targetClass.getName(), ex);
        }
    }

    private static <T> void setFieldValue(T instance, Class<T> targetClass, String fieldName, String value) {
        Field field = findField(targetClass, fieldName);
        if (field == null) {
            return;
        }
        field.setAccessible(true);
        Object converted = convertValue(field.getType(), value);
        try {
            field.set(instance, converted);
        } catch (IllegalAccessException ex) {
            throw new IllegalStateException("Failed to set field " + fieldName, ex);
        }
    }

    private static Field findField(Class<?> targetClass, String fieldName) {
        Class<?> current = targetClass;
        while (current != null) {
            try {
                return current.getDeclaredField(fieldName);
            } catch (NoSuchFieldException ex) {
                current = current.getSuperclass();
            }
        }
        return null;
    }

    private static Object convertValue(Class<?> fieldType, String value) {
        if (fieldType == String.class) {
            return value;
        }
        if (fieldType == Integer.class || fieldType == int.class) {
            return Integer.valueOf(value);
        }
        if (fieldType == Long.class || fieldType == long.class) {
            return Long.valueOf(value);
        }
        if (fieldType == LocalDateTime.class) {
            for (DateTimeFormatter fmt : DATETIME_FORMATTERS) {
                try {
                    return LocalDateTime.parse(value.trim(), fmt);
                } catch (Exception ignored) {}
            }
            throw new IllegalArgumentException("无法解析时间格式: " + value);
        }
        return value;
    }
}