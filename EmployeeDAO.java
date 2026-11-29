
import java.sql.*;

public class EmployeeDAO {

    // 1. Insert Employee
    public void insertEmployee(Employee e) {

        String query = "INSERT INTO employees VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, e.getEmployeeId());
            ps.setString(2, e.getEmployeeName());
            ps.setString(3, e.getDesignation());
            ps.setDouble(4, e.getSalary());
            ps.setString(5, e.getDepartment());

            ps.executeUpdate();

            System.out.println("Employee inserted successfully!");

        } catch (SQLException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }

    // 2. Search Employee using ID
    public Employee searchEmployee(int id) {

        String query = "SELECT * FROM employees WHERE employeeId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Employee e = new Employee(
                    rs.getInt("employeeId"),
                    rs.getString("employeeName"),
                    rs.getString("designation"),
                    rs.getDouble("salary"),
                    rs.getString("department")
                );

                return e;
            }

        } catch (SQLException ex) {
            System.out.println("Error: " + ex.getMessage());
        }

        return null;
    }

    // 3. Update Salary using Employee ID and New Salary
    public void updateSalary(int id, double newSalary) {

        String query =
            "UPDATE employees SET salary = ? WHERE employeeId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setDouble(1, newSalary);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Salary updated successfully!");
            } else {
                System.out.println("Employee not found!");
            }

        } catch (SQLException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }

    // 4. Overloaded Method: Update Salary by Percentage
    public void updateSalary(int id, double percentage,
                             boolean increment) {

        Employee e = searchEmployee(id);

        if (e != null) {

            double newSalary;

            if (increment) {
                newSalary = e.getSalary() +
                    (e.getSalary() * percentage / 100);
            } else {
                newSalary = e.getSalary() -
                    (e.getSalary() * percentage / 100);
            }

            updateSalary(id, newSalary);

        } else {
            System.out.println("Employee not found!");
        }
    }

    // 5. Display Employee Details
    public void displayEmployee(Employee e) {

        if (e != null) {

            System.out.println("\n===== EMPLOYEE DETAILS =====");

            System.out.println("Employee ID: " + e.getEmployeeId());
            System.out.println("Name: " + e.getEmployeeName());
            System.out.println("Designation: " + e.getDesignation());
            System.out.println("Salary: " + e.getSalary());
            System.out.println("Department: " + e.getDepartment());

        } else {
            System.out.println("Employee not found!");
        }
    }
}
