package com.sms.dao;

import com.sms.model.Employee;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

    Connection con;

    public EmployeeDAO() {

        con = DBConnection.getConnection();
    }

    // ADD EMPLOYEE

    public boolean addEmployee(Employee e) {

        boolean status = false;

        try {

            String sql =
                    "INSERT INTO employees(name,department,email,salary) VALUES(?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, e.getName());
            ps.setString(2, e.getDepartment());
            ps.setString(3, e.getEmail());
            ps.setDouble(4, e.getSalary());

            int rows = ps.executeUpdate();

            if (rows > 0) {

                status = true;
            }

        } catch (Exception ex) {

            ex.printStackTrace();
        }

        return status;
    }

    // VIEW ALL EMPLOYEES

    public List<Employee> getAllEmployees() {

        List<Employee> list =
                new ArrayList<>();

        try {

            String sql =
                    "SELECT * FROM employees";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                Employee e =
                        new Employee();

                e.setId(rs.getInt("id"));
                e.setName(rs.getString("name"));
                e.setDepartment(
                        rs.getString("department"));
                e.setEmail(
                        rs.getString("email"));
                e.setSalary(
                        rs.getDouble("salary"));

                list.add(e);
            }

        } catch (Exception ex) {

            ex.printStackTrace();
        }

        return list;
    }

    // DELETE EMPLOYEE

    public boolean deleteEmployee(int id) {

        boolean status = false;

        try {

            String sql =
                    "DELETE FROM employees WHERE id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows =
                    ps.executeUpdate();

            if (rows > 0) {

                status = true;
            }

        } catch (Exception ex) {

            ex.printStackTrace();
        }

        return status;
    }

    // GET EMPLOYEE BY ID

    public Employee getEmployeeById(int id) {

        Employee e = null;

        try {

            String sql =
                    "SELECT * FROM employees WHERE id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                e = new Employee();

                e.setId(rs.getInt("id"));
                e.setName(rs.getString("name"));
                e.setDepartment(
                        rs.getString("department"));
                e.setEmail(
                        rs.getString("email"));
                e.setSalary(
                        rs.getDouble("salary"));
            }

        } catch (Exception ex) {

            ex.printStackTrace();
        }

        return e;
    }

    // UPDATE EMPLOYEE

    public boolean updateEmployee(Employee e) {

        boolean status = false;

        try {

            String sql =
                    "UPDATE employees SET name=?,department=?,email=?,salary=? WHERE id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, e.getName());
            ps.setString(2, e.getDepartment());
            ps.setString(3, e.getEmail());
            ps.setDouble(4, e.getSalary());
            ps.setInt(5, e.getId());

            int rows =
                    ps.executeUpdate();

            if (rows > 0) {

                status = true;
            }

        } catch (Exception ex) {

            ex.printStackTrace();
        }

        return status;
    }
}