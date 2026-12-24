//package EmployeeManagementSystem.src.service;
package service;
import model.Employee;
import java.util.*;
import java.util.stream.Collectors;

public class EmployeeService {
    private final List<Employee> employees = new ArrayList<>();
    private final Set<Integer> employeeIds = new HashSet<>();

    public static boolean isValidEmail(String email) {
        return email != null && email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }

    public boolean addEmployee(Employee emp) {
        if (employeeIds.contains(emp.getId())) {
            return false;
        }
        employees.add(emp);
        employeeIds.add(emp.getId());
        return true;
    }

    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employees);
    }

    public Optional<Employee> findById(int id) {
        return employees.stream().filter(e -> e.getId() == id).findFirst();
    }

    public boolean updateEmployee(int id, String name, String email, String department, double salary, String contact) {
        Optional<Employee> opt = findById(id);
        if (opt.isEmpty()) {
            return false;
        }
        Employee emp = opt.get();
        emp.setName(name);
        emp.setEmail(email);
        emp.setDepartment(department);
        emp.setSalary(salary);
        emp.setContact(contact);
        return true;
    }

    public boolean deleteEmployee(int id) {
        Optional<Employee> opt = findById(id);
        if (opt.isEmpty()) {
            return false;
        }
        employees.remove(opt.get());
        employeeIds.remove(id);
        return true;
    }

    public List<Employee> searchByDepartment(String department) {
        return employees.stream()
                .filter(e -> e.getDepartment().equalsIgnoreCase(department))
                .collect(Collectors.toList());
    }

    public List<Employee> searchByName(String nameQuery) {
        String lower = nameQuery.toLowerCase();
        return employees.stream()
                .filter(e -> e.getName().toLowerCase().contains(lower))
                .collect(Collectors.toList());
    }

    public Optional<Employee> getHighestSalaryEmployee() {
        return employees.stream().max(Comparator.comparingDouble(Employee::getSalary));
    }

    public List<Employee> getSortedBySalaryDesc() {
        return employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .collect(Collectors.toList());
    }

    public List<Employee> getSortedByNameAsc() {
        return employees.stream()
                .sorted(Comparator.comparing(Employee::getName, String.CASE_INSENSITIVE_ORDER))
                .collect(Collectors.toList());
    }

    public List<Employee> getEmployeesAboveSalary(double threshold) {
        return employees.stream()
                .filter(e -> e.getSalary() > threshold)
                .collect(Collectors.toList());
    }

    public double getAverageSalary() {
        return employees.stream()
                .mapToDouble(Employee::getSalary)
                .average()
                .orElse(0.0);
    }

    public Map<String, Long> getDepartmentWiseCount() {
        return employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, TreeMap::new, Collectors.counting()));
    }

    public int getEmployeeCount() {
        return employees.size();
    }
}