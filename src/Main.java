//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Employee employee = new Employee("Жигалов Дмитрий Алексеевич", 5, 450);
        Employee employee1 = new Employee("Иванов Иван Иванович", 1, 50);
        Employee employee2 = new Employee("Макаров Александр Александрович", 2, 160);
        Employee employee3 = new Employee("Смирнов Алексей Алексеевич", 3, 210);
        Employee employee4 = new Employee("Иванова Ксения Александровна", 4, 330);
        Employee employee5 = new Employee("Виноградова Татьяна Ивановна", 5, 390);
        Employee employee6 = new Employee("Рогулина Ирина Николаевна", 1, 80);
        Employee employee7 = new Employee("Петров Дмитрий Михайлович", 2, 110);
        Employee employee8 = new Employee("Нечаева Маргорита Сергеевна", 3, 250);
        Employee employee9 = new Employee("Журавлев Александр Андреевич", 4, 320);

        EmployeeBook employeeBook = new EmployeeBook();
        employeeBook.addEmployee(employee);
        employeeBook.addEmployee(employee1);
        employeeBook.addEmployee(employee2);
        employeeBook.addEmployee(employee3);
        employeeBook.addEmployee(employee4);
        employeeBook.addEmployee(employee5);
        employeeBook.addEmployee(employee6);
        employeeBook.addEmployee(employee7);
        employeeBook.addEmployee(employee8);
        employeeBook.addEmployee(employee9);
        employeeBook.printAllEmployees();
        double sum = employeeBook.getAverageSalary();
        System.out.println(sum);
        employeeBook.printNalog("PROGRESSIVE");
        employeeBook.salaryIncreaseAsPercentage(5, 13);
        employeeBook.findingFirstEmployeeWithHigherSalary(5, 400);
        employeeBook.employeesWithSalariesPreviouslySet(300, 2);
        Employee testEmployee = new Employee("", 0, 120);
        System.out.println("Поиск сотрудника с зарплатой " + testEmployee.getSalary() + " " + employeeBook.employeeSearch(testEmployee));
        System.out.println("Есть ли свободная ячейка - " + employeeBook.filingOutBook(testEmployee));
        System.out.println("Сотрудник с " + employeeBook.gettingEmployeeByID(1));
    }
}