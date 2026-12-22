// Name: Agyeman Tweneboah Simon | Student ID: 22477593 | Question 3
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Esi Owusu", "E001", 4500),
            new HourlyEmployee("Yaw Darko", "E002", 20, 170),
            new CommissionEmployee("Akua Sarpong", "E003", 2000, 15000, 0.05),
            new Intern("Kwame Asante", "E004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.println(String.format("Total payroll: GHS %.2f", Payroll.totalPayroll(staff)));
        System.out.println(String.format("Bonus (10%%): GHS %.2f", Payroll.calculateBonus(staff[0])));
        System.out.println(String.format("Bonus (15%%): GHS %.2f", Payroll.calculateBonus(staff[0], 15)));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
