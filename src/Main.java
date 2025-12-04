public class Main {
    public static void main(String[] args) {

        try {
            AviationCompany company = new AviationCompany();

            company.addPlane(new PassengerPlane("Boeing 737", 3500, 2600, 150));
            company.addPlane(new CargoPlane("AN-124", 4800, 7000, 120));
            company.addPlane(new MilitaryPlane("F-16", 2200, 3200, 8));
            company.addPlane(new CargoPlane("Boeing 747-8F", 8130, 10100, 137));
            company.addPlane(new PassengerPlane("Airbus A320", 3600, 2400, 160));
            company.addPlane(new MilitaryPlane("MiG-29", 2100, 3500, 3));
            company.addPlane(new PassengerPlane("Embraer E195", 2600, 1900, 108));
            company.addPlane(new CargoPlane("C-5 Galaxy", 4440, 8200, 118));
            company.addPlane(new MilitaryPlane("F-22 Raptor", 3000, 4300, 5));
            company.addPlane(new PassengerPlane("Boeing 767", 11000, 5200, 269));

            System.out.print("--> Загальна пасажиромісткість: ");
            System.out.println(company.getTotalCapacity() + " пасажира.");

            System.out.print("\n--> Загальна вантажопідйомність: ");
            System.out.println(company.getTotalPayload() + " тонн.");

            company.sortByRange();
            System.out.println("\n--> Сортування за дальністю: ");
            company.getPlanes().forEach(System.out::println);

            System.out.println("\n--> Пошук літаків зі споживанням пального 1800–2500 л/год:");
            company.findByFuel(1800, 2500).forEach(System.out::println);

        } catch (Exception ex) {
            System.err.println("Увага! Виникла помилка: " + ex.getMessage());
        }
    }
}
