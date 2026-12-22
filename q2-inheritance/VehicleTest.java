// Name: Agyeman Tweneboah Simon | Student ID: 22477593 | Question 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 3.00, "Madina - Legon"),
            new Taxi("GT-5678-23", 5.00, true),
            new IntercityBus("AS-2468-22", 45, 20.00, "STC"),
            new VipBus("GE-1357-25", 30, 20.00, "VIP", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.println(String.format("Fare for 20 km: GHS %.2f", v.calculateFare(20)));
        }
    }
}
