/**
 * Клас, що описує пасажирський літак.
 * Має ненульову пасажиромісткість і нульову вантажопідйомність.
 */
public class PassengerPlane extends Plane {

    public PassengerPlane(String model, int range, double fuelConsumption, int capacity) {
        super(model, range, fuelConsumption, capacity, 0);
    }

    @Override
    public String toString() {
        return "Пасажирський: " + super.toString();
    }
}
