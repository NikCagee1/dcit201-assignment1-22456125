// Name: OKUMKO NICHOLAS TEYE-MENSAH
// Student ID: 22456125
// Question 3

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Akosua Owusu", "S001", 3500),
            new HourlyEmployee("Yaw Asante", "H002", 20, 170),
            new CommissionEmployee("Efua Quaye", "C003", 1500, 20000, 0.05),
            new Intern("Kwame Addo", "I004")
        };

        System.out.println("--- Staff ---");
        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("%nTotal payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        System.out.println("\n--- Bonus for " + staff[0].getName() + " ---");
        System.out.printf("Default (10%%): GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("Custom (15%%): GHS %.2f%n", Payroll.calculateBonus(staff[0], 15));

        System.out.println("\n--- Descriptions ---");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
