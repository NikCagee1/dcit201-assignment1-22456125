// Name: OKUMKO NICHOLAS TEYE-MENSAH
// Student ID: 22456125
// Question 2

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Vehicle("GR-1234-24", 15, 5.00),
            new Trotro("GT-2345-23", 18, 3.00, "Madina - Circle"),
            new Taxi("GW-3456-22", 10.00, true),
            new IntercityBus("AS-5678-24", 50, 40.00, "STC"),
            new VipBus("GN-6789-25", 40, 40.00, "VIP Jeoun", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getClass().getSimpleName() + ": " + v.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n%n", v.calculateFare(20));
        }

        // Extra check: a taxi without A/C pays no 20% increase
        Vehicle plainTaxi = new Taxi("GE-4567-21", 10.00, false);
        System.out.println("Extra check: " + plainTaxi.getDetails());
        System.out.printf("Fare for 20 km: GHS %.2f%n", plainTaxi.calculateFare(20));
    }
}
