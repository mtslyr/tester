package manzherok.at.util;

import lombok.SneakyThrows;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.List;



/**
 * Представляет БД-схему
 */
// FIXME: переопределить под свою схему
public class BackendPsqlSchema {
    private static final Logger log = LoggerFactory.getLogger(BackendPsqlSchema.class);

    // Scripts
    private static final String SELECT_ALL_SQL_SCRIPT = "selectAll.sql";

    private static final String FIND_GEO_AREA_WITH_SQL_SCRIPT = "findGeoAreaWith.sql";
    private static final String FIND_GEO_AREA_TYPE_STYLE_WITH_SQL = "findGeoAreaTypeStyleWith.sql";
    private static final String FIND_CAMERAS_WITH_ITS_LOCATION_TYPE_SQL_SCRIPT = "findCamerasWithLocationTypes.sql";
    private static final String FIND_LOCATION_SYNC_SETTINGS_SQL_SCRIPT = "findLocationSyncSettings.sql";
    private static final String FIND_DUTY_GROUPS_SQL_SCRIPT = "findDutyGroups.sql";
    private static final String FIND_DUTY_SESSION_WITH_TIMESTAMP_INTERVAL_SQL_SCRIPT = "findDutySessionWithTimestampInterval_query.sql";
    private static final String FIND_VEHICLE_ASSIGNMENT_SESSION_SQL_SCRIPT = "findVehicleAssignmentSession.sql";
    private static final String FIND_RESCUER_BY_SQL_SCRIPT = "findRescuerWith.sql";

    private static final String DELETE_VEHICLE_ASSIGNMENT_SESSION_SQL_SCRIPT = "deleteVehicleAssignmentSession.sql";
    private static final String DELETE_GEO_AREA_WITH_SQL_SCRIPT = "deleteGeoAreaWith.sql";
    private static final String DELETE_RESCUER_DUTY_HISTORY_WITH_OID_SQL_SCRIPT = "deleteRescuerDutyHistoryWithOid.sql";
    private static final String DELETE_RESCUER_WITH_SQL_SCRIPT = "deleteRescuerWith.sql";
    private static final String COUNT_ROWS_SQL_SCRIPT = "countRows.sql";


    public static void countRows(String tableName) throws Exception {
        String sqlTemplate = readSqlFromFile(COUNT_ROWS_SQL_SCRIPT);

        Map<String, String> params = new HashMap<>();
        params.put("tableName", tableName);

        Util.executeSqlQueryAndStash(sqlTemplate, params);
    }

    public static void findAll(String tableName) throws Exception {
        String sqlTemplate = readSqlFromFile(SELECT_ALL_SQL_SCRIPT);

        Map<String, String> params = new HashMap<>();
        params.put("tableName", tableName);

        Util.executeSqlQueryAndStash(sqlTemplate, params);
    }

    @SneakyThrows
    public static void findRescuerWith(String key, String value) {
        String sqlTemplate = readSqlFromFile(FIND_RESCUER_BY_SQL_SCRIPT);
        Map<String, String> params = new HashMap<>();
        params.put("key", key);
        params.put("value", value);

        Util.executeSqlQueryAndStash(sqlTemplate, params);
    }

    @SneakyThrows
    public static void deleteRescuerWith(String key, String value) {
        String sqlTemplate = readSqlFromFile(DELETE_RESCUER_WITH_SQL_SCRIPT);
        Map<String, String> params = new HashMap<>();
        params.put("key", key);
        params.put("value", value);

        Util.executeSqlUpdateAndStash(sqlTemplate, params);
    }

    @SneakyThrows
    public static void deleteRescuerDutyHistoryWithOid(String rescuerOid) {
        String sqlTemplate = readSqlFromFile(DELETE_RESCUER_DUTY_HISTORY_WITH_OID_SQL_SCRIPT);
        Map<String, String> params = new HashMap<>();
        params.put("rescuerOid", rescuerOid);

        Util.executeSqlUpdateAndStash(sqlTemplate, params);
    }

    @SneakyThrows
    public static void findRescuerByOid(int oid) {
        findRescuerWith("oid", String.valueOf(oid));
    }

    /**
     *
     * @param rescuerOid
     * @param vehicleOid
     * @return записи сессий назначения техники ORDER BY assigned_since DESC
     * @throws Exception
     */
    public static void findVehicleAssignmentSession(String rescuerOid, String vehicleOid) throws Exception {
        String sqlTemplate = readSqlFromFile(FIND_VEHICLE_ASSIGNMENT_SESSION_SQL_SCRIPT);
        Map<String, String> params = new HashMap<>();
        params.put("rescuerOid", rescuerOid);
        params.put("vehicleOid", vehicleOid);

        Util.executeSqlQueryAndStash(sqlTemplate, params);
    }

    public static void deleteVehicleAssignmentSession(String sessionOid) throws Exception {
        String sqlTemplate = readSqlFromFile(DELETE_VEHICLE_ASSIGNMENT_SESSION_SQL_SCRIPT);
        Map<String, String> params = new HashMap<>();
        params.put("sessionOid", sessionOid);

        Util.executeSqlUpdateAndStash(sqlTemplate, params);
    }

    public static void findDutySessionWithTimestampInterval(
        String dutyGroupOid,
        int minuteInterval
    ) throws Exception {
        String sqlTemplate = readSqlFromFile(FIND_DUTY_SESSION_WITH_TIMESTAMP_INTERVAL_SQL_SCRIPT);
        Map<String, String> params = new HashMap<>();
        params.put("dutyGroupOid", dutyGroupOid);
        params.put("interval", "%s minutes" .formatted(minuteInterval));

        Util.executeSqlQueryAndStash(sqlTemplate, params);
    }

    public static void findDutyGroups() throws Exception {
        String sql = readSqlFromFile(FIND_DUTY_GROUPS_SQL_SCRIPT);

        Util.executeSqlQueryAndStash(sql);
    }

    public static void findLocationSyncSettings() throws Exception {
        String sql = readSqlFromFile(FIND_LOCATION_SYNC_SETTINGS_SQL_SCRIPT);

        Util.executeSqlQueryAndStash(sql);
    }

    public static void findCamerasWithLocationTypes(LocationType type) throws Exception {
        String sqlTemplate = readSqlFromFile(FIND_CAMERAS_WITH_ITS_LOCATION_TYPE_SQL_SCRIPT);

        Map<String, String> params = new HashMap<>();
        params.put("locationType", type.getValue());

        Util.executeSqlQueryAndStash(sqlTemplate, params);
    }

    public static void findGeoAreaWith(String key, String value) throws Exception {
        String sqlTemplate = readSqlFromFile(FIND_GEO_AREA_WITH_SQL_SCRIPT);

        Map<String, String> params = new HashMap<>();
        params.put("key", key);
        params.put("value", value);

        Util.executeSqlQueryAndStash(sqlTemplate, params);
    }

    public static void deleteGeoAreaWith(String key, String value) throws Exception {
        String sqlTemplate = readSqlFromFile(DELETE_GEO_AREA_WITH_SQL_SCRIPT);

        Map<String, String> params = new HashMap<>();
        params.put("key", key);
        params.put("value", value);

        Util.executeSqlUpdateAndStash(sqlTemplate, params);
    }


    private static String readSqlFromFile(String fileName) throws IOException {
        try (InputStream is = Thread.currentThread().getContextClassLoader()
                                    .getResourceAsStream("sql/" + fileName)) {
            if (is == null) {
                throw new FileNotFoundException("Файл не найден: " + fileName);
            }
            return new String(is.readAllBytes(), StandardCharsets.UTF_8);
        }
    }


    public static int getMaxCamerasRoiOid() throws Exception {
        String sql = readSqlFromFile("getMaxCamerasRoiOid.sql");
        List<Map<String, Object>> resultList = new ArrayList<>();

        try(PreparedStatement prst = Util.getPreparedStatement(sql)) {
            ResultSet rs = prst.executeQuery();

            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();

            while (rs.next()) {
                Map<String, Object> row = new HashMap<>();
                for (int i = 1; i <= columnCount; i++) {
                    String columnName = metaData.getColumnName(i);
                    Object value = rs.getObject(i);
                    row.put(columnName, value);
                }
                resultList.add(row);
            }
        }

        return (int) resultList.get(0).get("max_oid");
    }

    public static List<Map<String, Object>> getCoordinates() throws Exception {
        String sql = readSqlFromFile("getCoords.sql");
        List<Map<String, Object>> resultList = new ArrayList<>();

        try(PreparedStatement prst = Util.getPreparedStatement(sql)) {
            ResultSet rs = prst.executeQuery();

            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();

            while (rs.next()) {
                Map<String, Object> row = new HashMap<>();
                for (int i = 1; i <= columnCount; i++) {
                    String columnName = metaData.getColumnName(i);
                    Object value = rs.getObject(i);
                    row.put(columnName, value);
                }
                resultList.add(row);
            }
        }

        return resultList;
    }

    public static Map<String, Object> getLastChangedRoiWithOid(int oid) throws Exception {
        String sql = readSqlFromFile("getLastRoiChangedAtWithOid.sql");
        List<Map<String, Object>> resultList = new ArrayList<>();

        try(PreparedStatement prst = Util.getPreparedStatement(sql)) {
            prst.setInt(1, oid);
            prst.setInt(2, oid);
            ResultSet rs = prst.executeQuery();

            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();

            while (rs.next()) {
                Map<String, Object> row = new HashMap<>();
                for (int i = 1; i <= columnCount; i++) {
                    String columnName = metaData.getColumnName(i);
                    Object value = rs.getObject(i);
                    row.put(columnName, value);
                }
                resultList.add(row);
            }
        }

        return resultList.get(0);
    }

    public static void deleteRoiById(int id) throws Exception {
        String sql = readSqlFromFile("deleteRoiById.sql");

        try (PreparedStatement prst = Util.getPreparedStatement(sql)) {
            prst.setInt(1, id);
            Util.executeSqlUpdateAndStash(prst.toString());
        }
    }

    public enum LocationType {
        SLOPE("SLOPE"),
        CABLE_CAR("CABLE_CAR"),
        RESTAURANT("RESTAURANT"),
        SPA("SPA"),
        RESCUERS_HOUSE("RESCUERS_HOUSE"),
        HOTEL("HOTEL"),
        BIKE_TRACK("BIKE_TRACK"),
        ECO_TRAIL("ECO_TRAIL");

        private final String value;

        LocationType(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }

        public static LocationType getLocationType(String value) {
            if (value == null) {
                return null;
            }

            for (LocationType type : values()) {
                if (type.getValue().equalsIgnoreCase(value)) {
                    return type;
                }
            }
            return null;
        }
    }

    public static class geo_areas {

        public static final String table = "geo_areas";
        public static final String is_active = "is_active";
        public static final String id = "id";

        private geo_areas() {}
    }
}
