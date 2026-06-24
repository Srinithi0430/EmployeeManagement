package in.kce.main;

import java.util.ArrayList;
import java.util.Scanner;

import in.kce.bean.Employee;
import in.kce.service.EmployeeService;

public class TestEmployee {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Employee Management");
        System.out.println("1. Store Employee");
        System.out.println("2. Update Employee");
        System.out.println("3. Fetch One Employee");
        System.out.println("4. Fetch All Employees");
        System.out.println("5. Delete Employee");

        int option = sc.nextInt();

        EmployeeService employeeService = new EmployeeService();

        switch (option) {

        case 1:

            System.out.println("Enter Employee ID:");
            int empId = sc.nextInt();

            System.out.println("Enter Employee Name:");
            String empName = sc.next();

            System.out.println("Enter Designation:");
            String desig = sc.next();

            boolean saveResult = employeeService.saveEmployee(empId, empName, desig);

            if (saveResult)
                System.out.println("Employee Saved Successfully");
            else
                System.out.println("Employee Not Saved");

            break;

        case 2:

            System.out.println("Enter Employee ID:");
            int updateId = sc.nextInt();

            System.out.println("Enter Employee Name:");
            String updateName = sc.next();

            System.out.println("Enter Designation:");
            String updateDesig = sc.next();

            boolean updateResult =
                    employeeService.updateEmployee(updateId, updateName, updateDesig);

            if (updateResult)
                System.out.println("Employee Updated Successfully");
            else
                System.out.println("Employee Not Updated");

            break;

        case 3:

            System.out.println("Enter Employee ID:");
            int fetchId = sc.nextInt();

            Employee emp = employeeService.getEmployee(fetchId);

            if (emp != null) {
                System.out.println("Id : " + emp.getEmpId());
                System.out.println("Name : " + emp.getEmpName());
                System.out.println("Designation : " + emp.getDesignation());
            } else {
                System.out.println("Employee Not Found");
            }

            break;

        case 4:

            ArrayList<Employee> empList = employeeService.getAllEmployees();

            if (empList.size() > 0) {

                for (Employee e : empList) {

                    System.out.println("Id : " + e.getEmpId());
                    System.out.println("Name : " + e.getEmpName());
                    System.out.println("Designation : " + e.getDesignation());
                    System.out.println("----------------------");
                }

            } else {
                System.out.println("No Employees Found");
            }

            break;

        case 5:

            System.out.println("Enter Employee ID:");
            int deleteId = sc.nextInt();

            boolean deleteResult =
                    employeeService.deleteEmployee(deleteId);

            if (deleteResult)
                System.out.println("Employee Deleted Successfully");
            else
                System.out.println("Employee Not Deleted");

            break;

        default:
            System.out.println("Invalid Choice");
        }

        sc.close();
    }
}
