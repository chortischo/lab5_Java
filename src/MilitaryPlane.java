/**
 * Клас, що описує військовий літак.
 * Має вантажопідйомність (може бути нульовою) і нульову пасажиромісткість.
 */
public class MilitaryPlane extends Plane {

    public MilitaryPlane(String model, int range, double fuelConsumption, double payload) {
        super(model, range, fuelConsumption, 0, payload);
    }

    @Override
    public String toString() {
        return "Військовий: " + super.toString();
    }
}
