public class EmployeeBook {

    private final Employee[] employees = new Employee[10];

    public boolean addEmployee(Employee employee) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                employees[i] = employee;
                return true;
            }
        }
        return false;
    }

    public void printAllEmployees() {
        for (Employee employee : employees) {
            if (employee != null) {
                System.out.println(employee);
            }
        }
    }

    public double calculateAverageSalary() {
        int sum = 0;
        int count = 0;

        for (Employee employee : employees) {
            if (employee == null) {
                break;
            }
            sum += employee.getSalary();
            count++;
        }

        if (count == 0) {
            return 0;
        }

        return (double) sum / count;
    }

    public void printTaxes(String type) {
        for (Employee employee : employees) {
            if (employee == null) {
                continue;
            }

            double tax;

            switch (type) {
                case "PROPORTIONAL":
                    tax = employee.getSalary() * 0.13;
                    break;

                case "PROGRESSIVE":
                    if (employee.getSalary() <= 150) {
                        tax = employee.getSalary() * 0.13;
                    } else if (employee.getSalary() <= 350) {
                        tax = employee.getSalary() * 0.17;
                    } else {
                        tax = employee.getSalary() * 0.21;
                    }
                    break;

                default:
                    System.out.println("Неизвестный тип налога");
                    continue;
            }

            System.out.println(employee.getFullName() + " — налог: " + tax);
        }
    }

    public void indexSalaryByDepartment(int department, int percent) {
        for (Employee employee : employees) {
            if (employee == null) {
                continue;
            }

            if (employee.getDepartment() != department) {
                continue;
            }

            int newSalary = employee.getSalary() * (100 + percent) / 100;
            employee.setSalary(newSalary);
        }
    }

    public void findFirstEmployeeByDepartmentAndSalary(int department, int salary) {
        for (int i = 0; i < employees.length; i++) {
            Employee employee = employees[i];

            if (employee == null) {
                continue;
            }

            if (employee.getDepartment() == department && employee.getSalary() > salary) {
                System.out.print("Позиция " + i + ": ");
                employee.printShortInfo();
                break;
            }
        }
    }

    public void printEmployeesWithSalaryLessThan(int wage, int employeeNumber) {
        int index = 0;
        int printed = 0;

        while (index < employees.length) {
            Employee employee = employees[index];

            if (employee == null) {
                break;
            }

            if (employee.getSalary() < wage) {
                employee.printShortInfo();
                printed++;

                if (printed == employeeNumber) {
                    break;
                }
            }

            index++;
        }
    }

    public boolean containsEmployee(Employee employee) {
        for (Employee e : employees) {
            if (e == null) {
                continue;
            }

            if (e.equals(employee)) {
                return true;
            }
        }
        return false;
    }

    public Employee getEmployeeById(int id) {
        for (Employee employee : employees) {
            if (employee != null && employee.getId() == id) {
                return employee;
            }
        }
        return null;
    }
}