package in.kce.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import in.kce.bean.Employee;
import in.kce.util.DBUtil;

public class EmployeeDAO {

    public boolean saveEmployee(Employee employee) {

        Connection connection = DBUtil.getConnection();

        String query =
                "insert into employee2(empid,empname,designation) values(?,?,?)";

        try {

            PreparedStatement ps =
                    connection.prepareStatement(query);

            ps.setInt(1, employee.getEmpId());
            ps.setString(2, employee.getEmpName());
            ps.setString(3, employee.getDesignation());

            int row = ps.executeUpdate();

            return row > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean updateEmployee(Employee employee) {

        Connection connection = DBUtil.getConnection();

        String query =
                "update employee2 set empname=?, designation=? where empid=?";

        try {

            PreparedStatement ps =
                    connection.prepareStatement(query);

            ps.setString(1, employee.getEmpName());
            ps.setString(2, employee.getDesignation());
            ps.setInt(3, employee.getEmpId());

            int row = ps.executeUpdate();

            return row > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean deleteEmployee(int empId) {

        Connection connection = DBUtil.getConnection();

        String query =
                "delete from employee2 where empid=?";

        try {

            PreparedStatement ps =
                    connection.prepareStatement(query);

            ps.setInt(1, empId);

            int row = ps.executeUpdate();

            return row > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public Employee getEmployee(int empId) {

        Connection connection = DBUtil.getConnection();

        String query =
                "select * from employee2 where empid=?";

        try {

            PreparedStatement ps =
                    connection.prepareStatement(query);

            ps.setInt(1, empId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Employee emp = new Employee();

                emp.setEmpId(rs.getInt(1));
                emp.setEmpName(rs.getString(2));
                emp.setDesignation(rs.getString(3));

                return emp;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public ArrayList<Employee> getAllEmployees() {

        Connection connection = DBUtil.getConnection();

        String query = "select * from employee2";

        ArrayList<Employee> list = new ArrayList<>();

        try {

            PreparedStatement ps =
                    connection.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Employee emp = new Employee();

                emp.setEmpId(rs.getInt(1));
                emp.setEmpName(rs.getString(2));
                emp.setDesignation(rs.getString(3));

                list.add(emp);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}