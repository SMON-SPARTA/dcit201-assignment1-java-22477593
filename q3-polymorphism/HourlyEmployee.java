// Name: Agyeman Tweneboah Simon | Student ID: 22477593 | Question 3
public class HourlyEmployee extends Employee {
    private final double hourlyRate;
    private final double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHoursWorked() { return hoursWorked; }

    @Override
    public double calculatePay() {
        if (hoursWorked <= 160) {
            return hourlyRate * hoursWorked;
        }
        double extraHours = hoursWorked - 160;
        return hourlyRate * 160 + hourlyRate * 1.5 * extraHours;
    }

    @Override
    public String getRole() { return "Hourly"; }
}
