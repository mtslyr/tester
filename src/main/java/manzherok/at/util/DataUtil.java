package manzherok.at.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.ArrayList;
import java.util.concurrent.ThreadLocalRandom;
import java.util.Arrays;

/**
 * Специфичные данные генерим в данном классе
 * Пока использую данный класс чтобы не захламлять Util
 */
public class DataUtil {
    private static final Logger log = LoggerFactory.getLogger(DataUtil.class);

    // валидный полигон (4 точки, без самопересечений, в диапазоне [0, 1])
    public static List<List<Double>> generateValidRoiPoints() {
        List<List<Double>> polygon = new ArrayList<>();

        // Генерируем прямоугольник со случайными размерами и положением
        Double width = 0.3d + ThreadLocalRandom.current().nextDouble() * 0.5d;
        Double height = 0.3d + ThreadLocalRandom.current().nextDouble() * 0.5d;
        Double x = ThreadLocalRandom.current().nextDouble() * (1 - width);
        Double y = ThreadLocalRandom.current().nextDouble() * (1 - height);

        polygon.add(Arrays.asList(x, y));
        polygon.add(Arrays.asList(x + width, y));
        polygon.add(Arrays.asList(x + width, y + height));
        polygon.add(Arrays.asList(x, y + height));

        return polygon;
    }

    // невалидные полигоны

    /**
     *
     * @param type [0,1,2,3,4]
     * @return
     */
    public static List<List<Double>> generateInvalidRoiPoints(int type) {

        switch (type) {
            case 0:
                return generateSelfIntersectingPolygon();
            case 1:
                return generateOutOfRangePolygon();
            case 2:
                return generateDegeneratePolygon();
            case 3:
                return generateSelfIntersectingPolygon();
            case 4:
                return allZeros();
            default:
                log.warn("Выбран неверный тип невалидного полигона");
                return null;
        }
    }

    // самопересекающийся полигон
    private static List<List<Double>> generateSelfIntersectingPolygon() {
        List<List<Double>> polygon = new ArrayList<>();
        polygon.add(0, Arrays.asList(0.2d, 0.2d));
        polygon.add(1, Arrays.asList(0.8d, 0.2d));
        polygon.add(2, Arrays.asList(0.2d, 0.2d));
        polygon.add(3, Arrays.asList(0.8d, 0.8d));
        return polygon;
    }

    // полигон с точками вне диапазона [0, 1]
    private static List<List<Double>> generateOutOfRangePolygon() {
        List<List<Double>> polygon = new ArrayList<>();
        polygon.add(0, Arrays.asList(-0.1d, 0.3d));
        polygon.add(1, Arrays.asList(0.7d, -0.2d));
        polygon.add(2, Arrays.asList(1.1d, 0.6d));
        polygon.add(3, Arrays.asList(0.4d, 1.2d));
        return polygon;
    }

    // вырожденный
    private static List<List<Double>> generateDegeneratePolygon() {
        List<List<Double>> polygon = new ArrayList<>();
        polygon.add(0, Arrays.asList(0.2d, 0.2d));
        polygon.add(1, Arrays.asList(0.4d, 0.2d));
        polygon.add(2, Arrays.asList(0.6d, 0.2d));
        polygon.add(3, Arrays.asList(0.8d, 0.2d));
        return polygon;
    }

    private static List<List<Double>> allZeros() {
        List<List<Double>> polygon = new ArrayList<>();
        var zeroPoint = Arrays.asList(0.0d, 0.0d);
        polygon.add(0, zeroPoint);
        polygon.add(1, zeroPoint);
        polygon.add(2, zeroPoint);
        polygon.add(3, zeroPoint);
        return polygon;
    }
}
