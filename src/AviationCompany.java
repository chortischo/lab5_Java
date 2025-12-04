import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Клас, що представляє авіакомпанію та містить список літаків.
 * Дозволяє виконувати операції над флотом компанії.
 */
public class AviationCompany {

    private final List<Plane> planes = new ArrayList<>();

    /**
     * Додає літак до списку.
     */
    public void addPlane(Plane plane) {
        if (plane == null) {
            throw new IllegalArgumentException("Увага! Літак не може бути null.");
        }
        planes.add(plane);
    }

    /**
     * Повертає копію списку літаків.
     */
    public List<Plane> getPlanes() {
        return List.copyOf(planes);
    }

    /**
     * Сортує літаки за дальністю польоту.
     */
    public void sortByRange() {
        planes.sort(Comparator.comparingInt(Plane::getRange));
    }

    /**
     * Обчислює загальну пасажиромісткість усіх літаків компанії.
     */
    public int getTotalCapacity() {
        return planes.stream().mapToInt(Plane::getCapacity).sum();
    }

    /**
     * Обчислює загальну вантажопідйомність флоту.
     */
    public double getTotalPayload() {
        return planes.stream().mapToDouble(Plane::getPayload).sum();
    }

    /**
     * Повертає список літаків, споживання пального яких належить діапазону.
     */
    public List<Plane> findByFuel(double min, double max) {
        if (min > max) {
            throw new IllegalArgumentException("Увага! Мінімальне значення не може бути більшим за максимальне.");
        }
        List<Plane> result = new ArrayList<>();
        for (Plane p : planes) {
            if (p.getFuelConsumption() >= min && p.getFuelConsumption() <= max) {
                result.add(p);
            }
        }
        return result;
    }
}
