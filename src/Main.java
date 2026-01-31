public class Main {

    public static void main(String[] args) {

        EmployeeBook book = new EmployeeBook();

        for (int i = 1; i <= 11; i++) {
            boolean added = book.addEmployee(
                    new Employee("Сотрудник " + i, i % 5 + 1, 50 + i * 30)
            );
            System.out.println("Добавление " + i + ": " + added);
        }

        System.out.println("\nВсе сотрудники:");
        book.printAllEmployees();

        System.out.println("\nСредняя зарплата:");
        System.out.println(book.calculateAverageSalary());

        System.out.println("\nНалоги PROPORTIONAL:");
        book.printTaxes("PROPORTIONAL");

        System.out.println("\nНалоги PROGRESSIVE:");
        book.printTaxes("PROGRESSIVE");

        System.out.println("\nИндексация отдела 2 на 10%");
        book.indexSalaryByDepartment(2, 10);
        book.printAllEmployees();

        System.out.println("\nПоиск первого сотрудника отдела 3 с зарплатой > 200:");
        book.findFirstEmployeeByDepartmentAndSalary(3, 200);

        System.out.println("\nПервые 2 сотрудника с зарплатой < 200:");
        book.printEmployeesWithSalaryLessThan(200, 2);

        Employee checkEmployee = new Employee("Сотрудник", 3, 137);
        System.out.println("\nЕсть ли сотрудник с зарплатой 137:");
        System.out.println(book.containsEmployee(checkEmployee));

        System.out.println("\nПоиск по id = 3:");
        System.out.println(book.getEmployeeById(3));
    }
}