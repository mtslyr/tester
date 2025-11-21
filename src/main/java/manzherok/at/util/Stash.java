package manzherok.at.util;

import io.restassured.common.mapper.TypeRef;
import io.restassured.response.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Храним здесь всё необходимое для тестрана
 */
public class Stash {

    Logger log = LoggerFactory.getLogger(Stash.class);
    private HashMap<String, Object> storage = new HashMap<>();

    private Stash() {}

    private static class Holder {
        private static final Stash INSTANCE = new Stash();
    }

    public static Stash getInstance() {
        return Holder.INSTANCE;
    }

    public void put(String key, Object value) {
        log.info("[STASH] Сохранен объект {} по ключу {}", value.toString(), key);

        if (key.equalsIgnoreCase("response")) {
            saveResponse(value);
        }
        storage.put(key, value);
    }

    public void saveResponse(Object response) {
        storage.put("response", response);
    }

    public void saveCurrentPage(Object page) {
        storage.put("currentPage", page);
    }

    public Object get(String key) {
        return storage.get(key);
    }

    public Response getResponse() {
        return ((Response) storage.get("response"));
    }

    public Object getCurrentPage() {
        return storage.get("currentPage");
    }

    public void saveSqlQueryResult(List<Map<String, Object>> sqlResult) {
        storage.put("sqlResult", sqlResult);
    }

    public void saveSqlUpdateResult(int affectedRows) {
        storage.put("sqlUpdateResult", affectedRows);
    }

    public List<Map<String, Object>> getSqlQueryResult() {
        return (List<Map<String, Object>>) storage.get("sqlResult");
    }

    public int getSqlUpdateResult() {
        return (int)storage.get("sqlUpdateResult");
    }

    // TODO: Автоматизировать очистку Stash после/перед началом теста
    public void clear() {
        log.info("[STASH] Stash был очищен.");
        storage.clear();
    }
}
