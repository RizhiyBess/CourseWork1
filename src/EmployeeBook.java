public class EmployeeBook {
    private Employee[] employees = new Employee[10];

    public void printAllEmployees() {
        for (Employee employee : employees) {
            if (employee != null) {
                System.out.println(employee);
            }
        }
    }

    public void addEmployee(Employee employee) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                employees[i] = employee;
                break;
            }
        }
    }

    public double getAverageSalary() {
        int employeeCount = 0;
        double sumSalary = 0;
        for (Employee employee : employees) {
            if (employee != null) {
                employeeCount++;
                sumSalary += employee.getSalary();
            }
        }
        return sumSalary / employeeCount;
    }

    public void printNalog(String nalogType) {
        for (Employee employee : employees) {
            if (employee != null) {
                int nalog = 0;
                switch (nalogType) {
                    case "PROPORTIONAL" -> {
                        nalog = 13;
                    }
                    case "PROGRESSIVE" -> {
                        if (employee.getSalary() < 150) {
                            nalog = 13;
                        }
                        if (employee.getSalary() < 350) {
                            nalog = 17;
                        } else {
                            nalog = 21;
                        }
                    }
                    default -> {
                    }
                }
                System.out.println(employee + ", " + nalog + "%");
            }
        }
    }

    public void salaryIncreaseAsPercentage(int departament, int percent) {
        for (Employee employee : employees) {
            if (employee != null && employee.getDepartment() == departament) {
                int currentSalary = employee.getSalary();
                int increasedSalary = currentSalary + (currentSalary * percent / 100);
                System.out.println(employee + ", зарплата после индексации " + increasedSalary);
                continue;
            }
        }
    }

    public void findingFirstEmployeeWithHigherSalary(int department, int wage) {
        for (Employee employee : employees) {
            if (employee != null && employee.getDepartment() == department && employee.getSalary() > wage) {
                employee.printShortInfo();
                break;
            }
        }
    }

    public void employeesWithSalariesPreviouslySet(int wage, int employeeNumber) {
        int foundCount = 0;
        int i = 0;
        while (i < employees.length && foundCount < employeeNumber) {
            Employee employee = employees[i++];
            if (employee != null && employee.getSalary() <= wage) {
                employee.printShortInfo();
                foundCount++;
                break;
            }
        }
    }

    public boolean employeeSearch(Employee target) {
        for (Employee employee : employees) {
            if (employee != null && employee.equals(target))
                return true;
        }
        return false;
    }

    public boolean filingOutBook(Employee newEmployee) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                employees[i] = newEmployee;
                return true;
            }
        }
        return false;
    }

    public Employee gettingEmployeeByID(long ID) {
        for (Employee employee : employees) {
            if (employee != null && employee.getId() == ID)
                return employee;
        }
        return null;
    }
}