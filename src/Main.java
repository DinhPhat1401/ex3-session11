import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new FullTimeEmployee(1, "Alice", 50000));
        employees.add(new FullTimeEmployee(2, "Bob", 50000));
        employees.add(new PartTimeEmployee(3, "Charlie", 20, 15));
        employees.add(new PartTimeEmployee(4, "David", 20, 15));
        employees.add(new PartTimeEmployee(5, "Eve", 20, 15));

        for (Employee employee : employees) {
            employee.showInfo();
            System.out.println("Salary: " + employee.calculateSalary());
            if (employee instanceof BonusEligible bonus) {
                System.out.println("Bonus: " + bonus.calculateBonus());
            }
            System.out.println("-----------------------------");
        }
    }
}