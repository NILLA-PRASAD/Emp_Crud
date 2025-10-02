package Task7.com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;
import java.sql.*;
import java.sql.Statement;

public class Employee_Db {
	private static final String URL = "jdbc:mysql://localhost:3306/emp_demo_db";
	private static final String USER = "root";
	private static final String PASSWORD = "your_password";

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
			System.out.println("Connected to Database!");

			while (true) {
				System.out.println("\n--- Employee Menu ---");
				System.out.println("1. Add Employee");
				System.out.println("2. View Employees");
				System.out.println("3. Update Employee");
				System.out.println("4. Delete Employee");
				System.out.println("5. Exit");
				System.out.print("Choose option: ");
				int choice = sc.nextInt();
				sc.nextLine();

				switch (choice) {
				case 1:

					System.out.print("Enter name: ");
					String name = sc.nextLine();
					System.out.print("Enter email: ");
					String email = sc.nextLine();
					System.out.print("Enter salary: ");
					double salary = sc.nextDouble();
					addEmployee(conn, name, email, salary);
					break;
				case 2:
					viewEmployees(conn);
					break;
				case 3:
					System.out.print("Enter Employee ID to update: ");
					int updateId = sc.nextInt();
					sc.nextLine();
					System.out.print("Enter new name: ");
					String newName = sc.nextLine();
					System.out.print("Enter new email: ");
					String newEmail = sc.nextLine();
					System.out.print("Enter new salary: ");
					double newSalary = sc.nextDouble();
					updateEmployee(conn, updateId, newName, newEmail, newSalary);
					break;
				case 4:
					System.out.print("Enter Employee ID to delete: ");
					int deleteId = sc.nextInt();
					deleteEmployee(conn, deleteId);
					break;
				case 5:
					System.out.println("Exiting...");
					return;
				default:
					System.out.println("❌ Invalid choice!");
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private static void addEmployee(Connection conn, String name, String email, double salary) throws SQLException {
		String sql = "INSERT INTO emptable (name, email, salary) VALUES (?, ?, ?)";
		try (PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setString(1, name);
			ps.setString(2, email);
			ps.setDouble(3, salary);
			int rows = ps.executeUpdate();
			if (rows > 0) {
				System.out.println(rows + " employee added ");
			} else {
				System.out.println(rows + " employee not added ");
			}
		}
	}

	private static void viewEmployees(Connection conn) throws SQLException {
		String sql = "SELECT * FROM employees";
		try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
			System.out.println("\n--- Employee List ---");
			while (rs.next()) {
				System.out.println(rs.getInt("id") + " | " + rs.getString("name") + " | " + rs.getString("email")
						+ " | " + rs.getDouble("salary"));
			}
		}
	}

	private static void updateEmployee(Connection conn, int id, String name, String email, double salary)
			throws SQLException {
		String sql = "UPDATE employees SET name = ?, email = ?, salary = ? WHERE id = ?";
		try (PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setString(1, name);
			ps.setString(2, email);
			ps.setDouble(3, salary);
			ps.setInt(4, id);
			int rows = ps.executeUpdate();
			if (rows > 0) {
				System.out.println(rows + " employee updated");
			} else {
				System.out.println(rows + " employee not updated");
			}
		}
	}

	private static void deleteEmployee(Connection conn, int id) throws SQLException {
		String sql = "DELETE FROM employees WHERE id = ?";
		try (PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setInt(1, id);
			int rows = ps.executeUpdate();
			if (rows > 0) {
				System.out.println(rows + " employee deleted");
			} else {
				System.out.println(rows + " employee not deleted");
			}
		}
	}
}
