package manzherok.at.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Set;
import java.util.HashSet;

public class DataValidator {
    private static final Logger log = LoggerFactory.getLogger(DataValidator.class);
    public static boolean isValidRoiPoints(List<List<Double>> roiPoints) {
        if (roiPoints == null || roiPoints.size() != 4) {
            return false;
        }

        if (!isInRange(roiPoints)) {
            log.warn("[VALIDATION] Точки вне допустимых значений");
            return false;
        }

        if (!hasUniquePoints(roiPoints)) {
            log.warn("[VALIDATION] Точки полигона повторяются");
            return false;
        }

        if (hasSelfIntersections(roiPoints)) {
            log.warn("[VALIDATION] Полигон имеет самопересечения");
            return false;
        }

        if (isDegenerate(roiPoints)) {
            log.warn("[VALIDATION] Вырожденный полигон");
            return false;
        }

        return true;
    }

    // все точки в диапазоне [0, 1]
    private static boolean isInRange(List<List<Double>> polygon) {
        for (List<Double> point : polygon) {
            if (point == null || point.size() != 2) {
                return false;
            }
            Double x = point.get(0);
            Double y = point.get(1);
            if (x < 0 || x > 1 || y < 0 || y > 1) {
                return false;
            }
        }
        return true;
    }

    // все точки уникальны
    private static boolean hasUniquePoints(List<List<Double>> polygon) {
        Set<String> pointSet = new HashSet<>();
        for (List<Double> point : polygon) {
            String pointStr = String.format("%.6d,%.6d", point.get(0), point.get(1));
            if (!pointSet.add(pointStr)) {
                return false;
            }
        }
        return true;
    }

    // самопересечения
    private static boolean hasSelfIntersections(List<List<Double>> polygon) {
        int n = polygon.size();

        for (int i = 0; i < n; i++) {
            List<Double> p1 = polygon.get(i);
            List<Double> p2 = polygon.get((i + 1) % n);

            for (int j = i + 2; j < n; j++) {
                // Пропускаем соседние стороны (они имеют общую вершину)
                if ((j + 1) % n == i) {
                    continue;
                }

                List<Double> p3 = polygon.get(j);
                List<Double> p4 = polygon.get((j + 1) % n);

                if (doSegmentsIntersect(p1, p2, p3, p4)) {
                    return true;
                }
            }
        }
        return false;
    }

    // пересечения двух отрезков
    private static boolean doSegmentsIntersect(List<Double> p1, List<Double> p2,
                                               List<Double> p3, List<Double> p4) {
        Double x1 = p1.get(0), y1 = p1.get(1);
        Double x2 = p2.get(0), y2 = p2.get(1);
        Double x3 = p3.get(0), y3 = p3.get(1);
        Double x4 = p4.get(0), y4 = p4.get(1);

        Double orient1 = orientation(x1, y1, x2, y2, x3, y3);
        Double orient2 = orientation(x1, y1, x2, y2, x4, y4);
        Double orient3 = orientation(x3, y3, x4, y4, x1, y1);
        Double orient4 = orientation(x3, y3, x4, y4, x2, y2);

        if (orient1 != orient2 && orient3 != orient4) {
            return true;
        }

        if (orient1 == 0 && onSegment(x1, y1, x2, y2, x3, y3)) return true;
        if (orient2 == 0 && onSegment(x1, y1, x2, y2, x4, y4)) return true;
        if (orient3 == 0 && onSegment(x3, y3, x4, y4, x1, y1)) return true;
        if (orient4 == 0 && onSegment(x3, y3, x4, y4, x2, y2)) return true;

        return false;
    }

    private static Double orientation(Double x1, Double y1, Double x2, Double y2, Double x3, Double y3) {
        Double val = (y2 - y1) * (x3 - x2) - (x2 - x1) * (y3 - y2);
        if (Math.abs(val) < 1e-10) return 0.0;
        return Double.valueOf((val > 0) ? 1 : -1);
    }

    private static boolean onSegment(Double px, Double py, Double rx, Double ry, Double qx, Double qy) {
        return qx <= Math.max(px, rx) && qx >= Math.min(px, rx) &&
                qy <= Math.max(py, ry) && qy >= Math.min(py, ry);
    }

    // не вырожденный
    private static boolean isDegenerate(List<List<Double>> polygon) {
        return calculateArea(polygon) < 1e-10;
    }

    //
    private static Double calculateArea(List<List<Double>> polygon) {
        Double area = 0.0;
        int n = polygon.size();

        for (int i = 0; i < n; i++) {
            List<Double> current = polygon.get(i);
            List<Double> next = polygon.get((i + 1) % n);

            area += current.get(0) * next.get(1) - next.get(0) * current.get(1);
        }

        return Math.abs(area) / 2.0d;
    }
}
