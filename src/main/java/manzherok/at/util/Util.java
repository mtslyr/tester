package manzherok.at.util;

import com.codeborne.selenide.Selenide;
import lombok.Getter;
import lombok.Setter;
import manzherok.at.core.DatabaseService;
import manzherok.at.core.KafkaService;
import manzherok.at.core.kafka.KafkaClient;
import org.apache.commons.text.StringSubstitutor;
import org.jetbrains.annotations.NotNull;
import lombok.SneakyThrows;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.time.OffsetDateTime;
import java.util.*;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class Util {

    private static Logger log = LoggerFactory.getLogger(Util.class);

    public static DatabaseService databaseService;
    public static KafkaService kafkaService;

    @Setter
    @Getter
    public static KafkaClient kafkaClient;


    private static void getSleep(double duration) {
        Long dur = (long) duration * 1000L;
        log.info("=====> SLEEPING " + duration + " SECONDS <=====");
        Selenide.sleep(dur);
    }

    //
    // SQL
    //

    /**
     * Выполняет SQL запрос и сохраняет данные в Stash
     * ВАЖНО: ResultSet НЕ сохраняется, т.к. он закрывается после использования
     * Вместо этого сохраняется List<Map> с результатом запроса
     * Получить итоговую коллекцию можно из Stash по ключу sqlResult
     */
    public static void executeSqlQueryAndStash(String sql) throws Exception {
        List<Map<String, Object>> resultData = executeQueryAndConvert(sql);

        logSqlQuery(sql);
        logSqlQueryResponse(resultData);

        // Сохраняем преобразованные данные в Stash
        Stash.getInstance().saveSqlQueryResult(resultData);
    }

    public static void executeSqlQueryAndStash(String sqlTemplate, Map<String, String> params) throws Exception {
        String sql = interpolate(sqlTemplate, params);
        executeSqlQueryAndStash(sql);
    }

    public static void executeSqlUpdateAndStash(String sql) throws Exception {
        try (Statement statement = databaseService.getConnection().createStatement()) {
            logSqlQuery(sql);
            int affectedRows = statement.executeUpdate(sql);
            Stash.getInstance().saveSqlUpdateResult(affectedRows);
        }
    }

    public static void executeSqlUpdateAndStash(String sqlTemplate, Map<String, String> params) throws Exception {
        String sql = interpolate(sqlTemplate, params);
        executeSqlUpdateAndStash(sql);
    }

    public static String generateATCode() {
        Random random = new Random();
        StringBuilder sb = new StringBuilder("AT_");

        for (int i = 0; i < 8; i++) {
            char letter = (char) ('A' + random.nextInt(26)); // A–Z
            sb.append(letter);
        }

        return sb.toString();
    }

    public static void compareWithCurrentTime(@NotNull String dateToCompare, Duration delay) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSSSSS");

        try {
            LocalDateTime localDateTime = LocalDateTime.parse(dateToCompare, formatter);
            OffsetDateTime dbDateTime = localDateTime.atOffset(ZoneOffset.UTC);
            OffsetDateTime now = OffsetDateTime.now().withOffsetSameLocal(ZoneOffset.UTC);
            Duration diff = Duration.between(dbDateTime, now).abs();

            log.info("[VALIDATION] Сравнение {} c {} по интервалу {}", dbDateTime, now, delay.toString());

            assertTrue(
                diff.compareTo(delay) <= 0,
                () -> String.format(
                    "Дата вне интервала ±%s. Разница: %s", delay, diff
                )
            );
        } catch (Exception e) {
            log.error("Ошибка при парсинге даты: {}", e.getMessage());
            throw new RuntimeException(e);
        }
    }

    private static String interpolate(String sqlTemplate, Map<String, String> params) {
        return StringSubstitutor.replace(sqlTemplate, params);
    }

    private static List<Map<String, Object>> executeQueryAndConvert(String sql) throws Exception {
        try (var statement = databaseService.getConnection().prepareStatement(sql)) {
            return executeQueryAndConvert(statement);
        }
    }

    private static List<Map<String, Object>> executeQueryAndConvert(PreparedStatement statement) throws SQLException {
        List<Map<String, Object>> resultList = new ArrayList<>();
        var resultSet = statement.executeQuery();

        ResultSetMetaData metaData = resultSet.getMetaData();
        int columnCount = metaData.getColumnCount();

        while (resultSet.next()) {
            Map<String, Object> row = new HashMap<>();
            for (int i = 1; i <= columnCount; i++) {
                String columnName = metaData.getColumnName(i);
                Object value = resultSet.getObject(i);
                row.put(columnName, value);
            }
            resultList.add(row);
        }

        return resultList;
    }

    private static void logSqlQuery(String sql) {
        log.info("[SQL] Метаданные запроса");
        log.info("[SQL] SQL Query:");
        for (String line : sql.split("\n")) {
            log.info("[SQL]   {}", line);
        }
    }

    private static void logSqlQueryResponse(List<Map<String, Object>> resultData) {
        log.info("[SQL] Ответ:");
        log.info("[SQL] Колонок: {}, Строк: {}",
            resultData.isEmpty() ? 0 : resultData.get(0).size(),
            resultData.size()
        );
    }

    public static PreparedStatement getPreparedStatement(String sql) throws SQLException {
        return databaseService.getConnection().prepareStatement(sql);
    }
}
