/**
 * Клас, що описує вантажний літак.
 * Має ненульову вантажопідйомність і нульову пасажиромісткість.
 */
public class CargoPlane extends Plane {

    public CargoPlane(String model, int range, double fuelConsumption, double payload) {
        super(model, range, fuelConsumption, 0, payload);
    }

    @Override
    public String toString() {
        return "Вантажний: " + super.toString();
    }
}
