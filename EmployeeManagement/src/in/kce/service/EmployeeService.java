package in.kce.service;

import java.util.ArrayList;

import in.kce.bean.Employee;
import in.kce.dao.EmployeeDAO;

public class EmployeeService {

    public boolean saveEmployee(int empId, String empName, String desig) {

        Employee emp = new Employee();
        emp.setEmpId(empId);
        emp.setEmpName(empName);
        emp.setDesignation(desig);

        return new EmployeeDAO().saveEmployee(emp);
    }

    public boolean updateEmployee(int empId, String empName, String desig) {

        Employee emp = new Employee();
        emp.setEmpId(empId);
        emp.setEmpName(empName);
        emp.setDesignation(desig);

        return new EmployeeDAO().updateEmployee(emp);
    }

    public boolean deleteEmployee(int empId) {

        return new EmployeeDAO().deleteEmployee(empId);
    }

    public Employee getEmployee(int empId) {

        return new EmployeeDAO().getEmployee(empId);
    }

    public ArrayList<Employee> getAllEmployees() {

        return new EmployeeDAO().getAllEmployees();
    }
}