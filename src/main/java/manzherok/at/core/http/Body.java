package manzherok.at.core.http;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.util.DefaultPrettyPrinter;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jayway.jsonpath.DocumentContext;
import com.jayway.jsonpath.JsonPath;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

/**
 * Класс-обёртка для работы с JSON телом запроса
 */
public class Body {
    public static final String PATH_TO_JSON = System.getProperty("user.dir") + "/src/test/resources/dto/";
    private static final Logger log = LoggerFactory.getLogger(Body.class);
    private static final ObjectMapper objectMapper = new ObjectMapper();
    private final Map<String, Object> jsonMap;
    private String rawJson;

    public Body() {
        this.jsonMap = new HashMap<>();
    }

    public Body(@NotNull String jsonString) {
        try {
            this.jsonMap = objectMapper.readValue(jsonString, Map.class);
            this.rawJson = jsonString;
        } catch (JsonProcessingException e) {
            log.warn("Ошибка парсинга JSON строки: {}", jsonString);
            throw new IllegalArgumentException("Некорректный JSON формат", e);
        }
    }

    public Body(@NotNull Map<String, Object> map) {
        this.jsonMap = new HashMap<>(map);
    }

    public Body add(@NotNull String key, Object value) {
        jsonMap.put(key, value);
        this.rawJson = null;
        return this;
    }

    public Body addAll(@NotNull Map<String, ?> fields) {
        jsonMap.putAll(fields);
        this.rawJson = null;
        return this;
    }

    public Body remove(@NotNull String key) {
        jsonMap.remove(key);
        this.rawJson = null;
        return this;
    }

    public Body addNested(@NotNull String parentKey, @NotNull String key, Object value) {
        @SuppressWarnings("unchecked")
        Map<String, Object> nested = (Map<String, Object>) jsonMap.getOrDefault(parentKey, new HashMap<>());
        nested.put(key, value);
        jsonMap.put(parentKey, nested);
        this.rawJson = null;
        return this;
    }

    public Body addObject(@NotNull String key, @NotNull Body nestedBody) {
        jsonMap.put(key, nestedBody.toMap());
        this.rawJson = null;
        return this;
    }

    public Object get(@NotNull String key) {
        return jsonMap.get(key);
    }

    public String getString(@NotNull String key) {
        Object value = jsonMap.get(key);
        return value != null ? value.toString() : null;
    }

    public Integer getInt(@NotNull String key) {
        Object value = jsonMap.get(key);
        return value instanceof Number ? ((Number) value).intValue() : null;
    }

    public Boolean getBoolean(@NotNull String key) {
        Object value = jsonMap.get(key);
        return value instanceof Boolean ? (Boolean) value : null;
    }

    public Map<String, Object> toMap() {
        return new HashMap<>(jsonMap);
    }

    public String toString() {
        if (rawJson == null) {
            try {
                rawJson = objectMapper.writeValueAsString(jsonMap);
            } catch (JsonProcessingException e) {
                log.warn("Ошибка преобразования в JSON строку: {}", e);
                throw new RuntimeException("Ошибка создания JSON", e);
            }
        }
        return rawJson;
    }

    public String toPrettyString() {
        try {

            // Меняем PrettyPrinter чтобы он не ставил пробелы вокруг ":"
            // (для простого copy-paste в Postman или куда ещё)
            DefaultPrettyPrinter pp = new DefaultPrettyPrinter()
                .withoutSpacesInObjectEntries()
                .withArrayIndenter(new DefaultPrettyPrinter.NopIndenter());

            return objectMapper
                .writer(pp)
                .writeValueAsString(jsonMap);
        } catch (JsonProcessingException e) {
            log.warn("Ошибка печати JSON", e);
            return toString();
        }
    }

    public boolean containsKey(@NotNull String key) {
        return jsonMap.containsKey(key);
    }

    public boolean isEmpty() {
        return jsonMap.isEmpty();
    }

    public int size() {
        return jsonMap.size();
    }

    public void clear() {
        jsonMap.clear();
        this.rawJson = null;
    }

    public static Body create() {
        return new Body();
    }

    public static Body from(@NotNull String jsonString) {
        return new Body(jsonString);
    }

    public static Body from(@NotNull Map<String, Object> map) {
        return new Body(map);
    }

    public static Body fromObject(@NotNull Object object) {
        try {
            String jsonString = objectMapper.writeValueAsString(object);
            return new Body(jsonString);
        } catch (JsonProcessingException e) {
            log.warn("Ошибка преобразования объекта в JSON\n{}", e);
            throw new RuntimeException("Ошибка преобразования объекта", e);
        }
    }

    /**
     * @param filePath путь от "src/test/resources/dto/". Если путь до файла src/test/resources/dto/some/json.json,
     *                    то передаем в метод только "some/json.json".
     * @return загружает JSON из файла
     */
    public static Body fromFile(@NotNull String filePath) {
        try {
            String normalizedPath = filePath.startsWith("/") ? filePath.substring(1) : filePath;

            Path fullPath = Paths.get(PATH_TO_JSON + normalizedPath);
            String jsonContent = Files.readString(fullPath);

            return new Body(jsonContent);
        } catch (IOException e) {
            log.warn("Ошибка чтения файла: {}", filePath);
            throw new RuntimeException("Не удалось прочитать файл: " + filePath, e);
        }
    }

    public io.restassured.path.json.JsonPath toJsonPath() {
        return io.restassured.path.json.JsonPath.from(toString());
    }

    public DocumentContext toDocumentContext() {
        return JsonPath.parse(toString());
    }

    public Object getByJsonPath(@NotNull String jsonPath) {
        return toDocumentContext().read(jsonPath);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Body jsonBody = (Body) o;
        return jsonMap.equals(jsonBody.jsonMap);
    }

    @Override
    public int hashCode() {
        return jsonMap.hashCode();
    }

    public void renameKey(String oldKey, String newKey) {
        if (jsonMap.containsKey(newKey)) {
            throw new RuntimeException("Нельзя переименовать ключ '%s' в '%s': ключ '%s' уже существует".formatted(oldKey, newKey, newKey));
        }

        jsonMap.put(newKey, jsonMap.get(oldKey));
        jsonMap.remove(oldKey);
    }

    public static class GeoAreaKeys {
        public static final String area_type = "area_type";
        public static final String oid = "oid";
        public static final String items = "items";
        public static final String limit = "limit";
        public static final String offset = "offset";
        public static final String name = "name";
        public static final String style_details = "style_details";
        public static final String coordinates = "coordinates";
        public static final String description = "description";

        private GeoAreaKeys() {}
    }

    public static class GeoAreaEnums {

        public static class area_type {

            public static final String rest = "rest";
            public static final String riding = "riding";
            public static final String hotel = "hotel";
            public static final String riding_exit = "riding_exit";
            public static final String unknown = "unknown";

            private area_type(){}
        }


        private GeoAreaEnums() {}
    }


    public static class BadRequestResponse {
        public static final String detail = "detail";
        public static final String error = "error";

        private BadRequestResponse() {}
    }

}