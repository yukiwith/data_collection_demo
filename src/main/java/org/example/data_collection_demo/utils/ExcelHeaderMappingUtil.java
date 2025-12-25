package org.example.data_collection_demo.utils;

import org.apache.commons.lang3.StringUtils;
import org.yaml.snakeyaml.Yaml;

import java.io.InputStream;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public final class ExcelHeaderMappingUtil {

    private static final String classpathYamlPath = "excel/excel-header-mapping.yml";
    private static final ConcurrentHashMap<String, Map<String, String>> CACHE = new ConcurrentHashMap<>();


    private ExcelHeaderMappingUtil() {}

    public static Map<String, String> getHeaderToFieldMapping(String templateName) {
        Objects.requireNonNull(classpathYamlPath, "classpathYamlPath");
        Objects.requireNonNull(templateName, "templateName");

        String cacheKey = cacheKey(classpathYamlPath, templateName);

        // computeIfAbsent：并发下保证同一个 key 只会构建一次
        return CACHE.computeIfAbsent(cacheKey, k ->
                loadHeaderToFieldMapping(templateName)
        );
    }

    private static String cacheKey(String yamlPath, String template) {
        return yamlPath.trim() + "::" + template.trim();
    }

    /**
     * @return 不可变 Map：key=Excel表头，value=Java字段名
     * @description 从 classpath 读取 YAML，并将指定模板解析为：Map<Excel表头, Java字段名>
     * @author dev_lh
     * @time 2025/12/25 10:23
     */
    public static Map<String, String> loadHeaderToFieldMapping(String templateName) {
        Objects.requireNonNull(classpathYamlPath, "classpathYamlPath");
        Objects.requireNonNull(templateName, "templateName");
        // 获取表头-属性名转换Map
        Map<String, Object> root = loadYamlAsMap();
        Object templateNode = root.get(templateName);
        if (!(templateNode instanceof Map)) {
            throw new IllegalArgumentException("Template not found or invalid: " + templateName
                    + ", yaml=" + classpathYamlPath);
        }

        Map<?, ?> fieldToHeaders = (Map<?, ?>) templateNode;

        Map<String, String> headerToField = new LinkedHashMap<>();

        for (Map.Entry<?, ?> entry : fieldToHeaders.entrySet()) {
            String fieldName = normalizeKey(entry.getKey());

            Object headersNode = entry.getValue();
            List<String> headers = normalizeHeaders(headersNode, fieldName);

            for (String header : headers) {
                // 表头归一化（去前后空白）
                String normalizedHeader = header.trim();
                if (normalizedHeader.isEmpty()) {
                    continue;
                }

                // 同一个表头不能被映射到不同字段
                String existing = headerToField.get(normalizedHeader);
                if (existing != null && !existing.equals(fieldName)) {
                    throw new IllegalStateException("Duplicate header mapping detected. header='"
                            + normalizedHeader + "', field1='" + existing + "', field2='" + fieldName
                            + "', template='" + templateName + "', yaml='" + classpathYamlPath + "'");
                }

                headerToField.put(normalizedHeader, fieldName);
            }
        }

        return Collections.unmodifiableMap(headerToField);
    }

    /**
     * @return  Map<String, Object>
     * @description 读取 YAML 为 Map<String, Object>
     * @author dev_lh
     * @time 2025/12/25 11:26
     */
    @SuppressWarnings("unchecked")
    private static Map<String, Object> loadYamlAsMap() {
        InputStream in = ExcelHeaderMappingUtil.class.getClassLoader()
                .getResourceAsStream(classpathYamlPath);
        if (in == null) {
            throw new IllegalStateException("YAML not found on classpath: " + classpathYamlPath);
        }
        Object loaded = new Yaml().load(in);
        if (loaded == null) {
            return Collections.emptyMap();
        }
        if (!(loaded instanceof Map)) {
            throw new IllegalStateException("YAML root must be a map. yaml=" + classpathYamlPath);
        }
        // 转换为 Map<String, Object>类型
        Map<?, ?> raw = (Map<?, ?>) loaded;
        Map<String, Object> root = new LinkedHashMap<>();
        for (Map.Entry<?, ?> e : raw.entrySet()) {
            root.put(String.valueOf(e.getKey()), e.getValue());
        }
        return root;
    }

    private static String normalizeKey(Object key) {
        if (key == null) {
            throw new IllegalStateException("Null " + key + " in yaml.");
        }
        if (StringUtils.isEmpty((String) key)) {
            throw new IllegalStateException("Blank " + key + " in yaml.");
        }
        return (String) key;
    }

    /**
     * @return a
     * @description 允许 headers 写成：["产品编码", "产品编号"] 或者 "产品编码"
     * @author dev_l
     * @time 2025/12/25 11:07
     */
    private static List<String> normalizeHeaders(Object headersNode, String fieldName) {
        if (headersNode == null) {
            return Collections.emptyList();
        }
        if (headersNode instanceof List) {
            List<?> list = (List<?>) headersNode;
            List<String> out = new ArrayList<>(list.size());
            for (Object o : list) {
                if (o == null) continue;
                String s = String.valueOf(o).trim();
                if (!s.isEmpty()) out.add(s);
            }
            return out;
        }
        if (headersNode instanceof String) {
            String s = ((String) headersNode).trim();
            return s.isEmpty() ? Collections.emptyList() : List.of(s);
        }
        throw new IllegalStateException("Headers must be a list (or string) for field='"
                + fieldName + "'. Actual type=" + headersNode.getClass().getName());
    }
}

