/**
 * Абстрактний базовий клас, що описує літак.
 * Містить спільні поля та поведінку для всіх типів літаків.
 */
public abstract class Plane {

    private final String model;              // назва літака
    private final int range;                 // дальність польоту, км
    private final double fuelConsumption;    // споживання пального, л/год
    private final int capacity;              // пасажиромісткість
    private final double payload;            // вантажопідйомність, тонни

    public Plane(String model, int range, double fuelConsumption, int capacity, double payload) {
        if (range <= 0 || fuelConsumption <= 0) {
            throw new IllegalArgumentException("Увага! Дальність та споживання пального повинні бути додатними.");
        }
        this.model = model;
        this.range = range;
        this.fuelConsumption = fuelConsumption;
        this.capacity = capacity;
        this.payload = payload;
    }

    public String getModel() {
        return model;
    }

    public int getRange() {
        return range;
    }

    public double getFuelConsumption() {
        return fuelConsumption;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getPayload() {
        return payload;
    }

    @Override
    public String toString() {
        return String.format("%s | Дальність=%d км. | Паливо=%.1f л/год. | Пасажири=%d | Вантаж=%.1f т.",
                model, range, fuelConsumption, capacity, payload);
    }
}
