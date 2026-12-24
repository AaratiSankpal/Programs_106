//package EmployeeManagementSystem.src.main;

package main;
import model.Employee;
import service.EmployeeService;
import java.util.List;
import java.util.Map;
import java.util.Scanner;




public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeService service = new EmployeeService();

        while (true) {
            System.out.println("\n==========================================");
            System.out.println("       EMPLOYEE MANAGEMENT SYSTEM");
            System.out.println("==========================================");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee By ID");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Search By Department");
            System.out.println("7. Highest Salary Employee");
            System.out.println("8. Sort Employees By Salary");
            System.out.println("9. Employee Count");
            System.out.println("10. Exit");
            System.out.println("11. Search By Name (Challenge)");
            System.out.println("12. Salary > ₹40,000 (Challenge)");
            System.out.println("13. Average Salary (Challenge)");
            System.out.println("14. Department-Wise Count (Challenge)");
            System.out.println("15. Sort Employees By Name (Challenge)");
            System.out.print("\nEnter Your Choice: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter a number.");
                continue;
            }

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter Employee ID: ");
                    int id = Integer.parseInt(sc.nextLine().trim());
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine().trim();

                    String email;
                    while (true) {
                        System.out.print("Enter Email: ");
                        email = sc.nextLine().trim();
                        if (EmployeeService.isValidEmail(email)) break;
                        System.out.println("Invalid email format. Try again.");
                    }

                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine().trim();
                    System.out.print("Enter Salary: ");
                    double salary = Double.parseDouble(sc.nextLine().trim());
                    System.out.print("Enter Contact: ");
                    String contact = sc.nextLine().trim();

                    Employee emp = new Employee(id, name, email, dept, salary, contact);
                    if (service.addEmployee(emp)) {
                        System.out.println("\nEmployee added successfully!");
                    } else {
                        System.out.println("\nEmployee with ID " + id + " already exists!");
                    }
                }
                case 2 -> {
                    List<Employee> list = service.getAllEmployees();
                    if (list.isEmpty()) System.out.println("No employees found.");
                    else list.forEach(System.out::println);
                }
                case 3 -> {
                    System.out.print("Enter Employee ID: ");
                    int id = Integer.parseInt(sc.nextLine().trim());
                    service.findById(id)
                            .ifPresentOrElse(System.out::println, () -> System.out.println("Employee not found."));
                }
                case 4 -> {
                    System.out.print("Enter Employee ID to update: ");
                    int id = Integer.parseInt(sc.nextLine().trim());
                    if (service.findById(id).isEmpty()) {
                        System.out.println("Employee not found.");
                        break;
                    }
                    System.out.print("Enter New Name: ");
                    String name = sc.nextLine().trim();

                    String email;
                    while (true) {
                        System.out.print("Enter New Email: ");
                        email = sc.nextLine().trim();
                        if (EmployeeService.isValidEmail(email)) break;
                        System.out.println("Invalid email format. Try again.");
                    }

                    System.out.print("Enter New Department: ");
                    String dept = sc.nextLine().trim();
                    System.out.print("Enter New Salary: ");
                    double salary = Double.parseDouble(sc.nextLine().trim());
                    System.out.print("Enter New Contact: ");
                    String contact = sc.nextLine().trim();

                    service.updateEmployee(id, name, email, dept, salary, contact);
                    System.out.println("Employee updated successfully!");
                }
                case 5 -> {
                    System.out.print("Enter Employee ID to delete: ");
                    int id = Integer.parseInt(sc.nextLine().trim());
                    if (service.findById(id).isEmpty()) {
                        System.out.println("Employee not found.");
                        break;
                    }
                    System.out.print("Are you sure you want to delete ID " + id + "? (y/n): ");
                    String confirm = sc.nextLine().trim();
                    if (confirm.equalsIgnoreCase("y") && service.deleteEmployee(id)) {
                        System.out.println("Employee deleted.");
                    } else {
                        System.out.println("Deletion cancelled.");
                    }
                }
                case 6 -> {
                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine().trim();
                    List<Employee> matches = service.searchByDepartment(dept);
                    if (matches.isEmpty()) System.out.println("No employees in " + dept);
                    else matches.forEach(System.out::println);
                }
                case 7 -> service.getHighestSalaryEmployee()
                        .ifPresentOrElse(
                                e -> System.out.println("Highest Salary: " + e),
                                () -> System.out.println("No employees available.")
                        );
                case 8 -> {
                    List<Employee> sorted = service.getSortedBySalaryDesc();
                    if (sorted.isEmpty()) System.out.println("No employees available.");
                    else sorted.forEach(System.out::println);
                }
                case 9 -> System.out.println("Total Employees: " + service.getEmployeeCount());
                case 10 -> {
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                }
                case 11 -> {
                    System.out.print("Enter Name to search: ");
                    String q = sc.nextLine().trim();
                    List<Employee> matches = service.searchByName(q);
                    if (matches.isEmpty()) System.out.println("No matching employees.");
                    else matches.forEach(System.out::println);
                }
                case 12 -> {
                    List<Employee> highEarners = service.getEmployeesAboveSalary(40000);
                    if (highEarners.isEmpty()) System.out.println("No employees earning > ₹40,000.");
                    else highEarners.forEach(System.out::println);
                }
                case 13 -> System.out.printf("Average Salary: ₹%.2f%n", service.getAverageSalary());
                case 14 -> {
                    Map<String, Long> counts = service.getDepartmentWiseCount();
                    if (counts.isEmpty()) System.out.println("No department data.");
                    else counts.forEach((dept, count) -> System.out.println(dept + ": " + count));
                }
                case 15 -> {
                    List<Employee> sorted = service.getSortedByNameAsc();
                    if (sorted.isEmpty()) System.out.println("No employees available.");
                    else sorted.forEach(System.out::println);
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }
}