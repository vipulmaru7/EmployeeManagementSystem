package repository;

import model.Employee;
import java.util.*;

public class EmployeeRepository {

    private List<Employee> empList = new ArrayList<>();

    public void add(Employee emp) {
        empList.add(emp);
    }

    public List<Employee> getAll() {
        return empList;
    }

    public Employee findById(int id) {
        for(Employee e : empList) {
            if(e.getId() == id) return e;
        }
        return null;
    }

    public void delete(int id) {
        empList.removeIf(e -> e.getId() == id);
    }
}