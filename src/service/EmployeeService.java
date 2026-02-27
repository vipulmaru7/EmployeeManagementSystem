package service;

import model.Employee;
import repository.EmployeeRepository;

public class EmployeeService {

    private EmployeeRepository repo = new EmployeeRepository();

    public void addEmployee(Employee emp) {
        repo.add(emp);
        System.out.println("Employee Added!");
    }

    public void viewEmployees() {
        for(Employee e : repo.getAll()) {
            System.out.println(e.getId()+" | "+e.getName()+" | "+e.getDepartment()+" | "+e.getSalary());
        }
    }

    public void searchEmployee(int id) {
        Employee e = repo.findById(id);
        if(e != null)
            System.out.println("Found: " + e.getName());
        else
            System.out.println("Not Found!");
    }

    public void deleteEmployee(int id) {
        repo.delete(id);
        System.out.println("Deleted!");
    }
}