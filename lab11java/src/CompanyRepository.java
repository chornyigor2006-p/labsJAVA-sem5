import java.sql.*;

public class CompanyRepository {
    private final DatabaseConnection dbConnection;

    public CompanyRepository(DatabaseConnection dbConnection) {
        this.dbConnection = dbConnection;
    }

    public void printAllEmployees() {
        String sql = """
                SELECT e.employee_id, e.last_name, e.first_name, e.position, d.name AS dept_name
                FROM employees e
                JOIN departments d ON e.department_id = d.department_id
                ORDER BY e.employee_id
                """;
        System.out.println("\n=== СПИСОК ВСІХ СПІВРОБІТНИКІВ ===");
        try (Connection conn = dbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                String position = rs.getString("position");
                System.out.printf("ID: %d | %s %s | Посада: %s | Відділ: %s%n",
                        rs.getInt("employee_id"),
                        rs.getString("last_name"),
                        rs.getString("first_name"),
                        position != null ? position : "Не вказано",
                        rs.getString("dept_name").trim());
            }
        } catch (SQLException e) {
            System.err.println("Помилка отримання співробітників: " + e.getMessage());
        }
    }

    public void printAllTasks() {
        String sql = """
                SELECT t.task_id, t.description, e.last_name, e.first_name
                FROM tasks t
                JOIN employees e ON t.employee_id = e.employee_id
                ORDER BY t.task_id
                """;
        System.out.println("\n=== СПИСОК ВСІХ ЗАВДАНЬ ===");
        try (Connection conn = dbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                System.out.printf("ID: %d | Завдання: %-35s | Виконавець: %s %s%n",
                        rs.getInt("task_id"),
                        rs.getString("description"),
                        rs.getString("last_name"),
                        rs.getString("first_name"));
            }
        } catch (SQLException e) {
            System.err.println("Помилка отримання завдань: " + e.getMessage());
        }
    }

    public void printEmployeesByDepartment(int departmentId) {
        String sql = """
                SELECT e.employee_id, e.last_name, e.first_name, e.position, d.name AS dept_name
                FROM employees e
                JOIN departments d ON e.department_id = d.department_id
                WHERE d.department_id = ?
                """;
        System.out.printf("\n=== СПІВРОБІТНИКИ ВІДДІЛУ (ID: %d) ===%n", departmentId);
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, departmentId);
            try (ResultSet rs = pstmt.executeQuery()) {
                boolean found = false;
                while (rs.next()) {
                    found = true;
                    String position = rs.getString("position");
                    System.out.printf("ID: %d | %s %s | Посада: %s | Відділ: %s%n",
                            rs.getInt("employee_id"),
                            rs.getString("last_name"),
                            rs.getString("first_name"),
                            position != null ? position : "Не вказано",
                            rs.getString("dept_name").trim());
                }
                if (!found) {
                    System.out.println("Співробітників у цьому відділі не знайдено.");
                }
            }
        } catch (SQLException e) {
            System.err.println("Помилка пошуку за відділом: " + e.getMessage());
        }
    }

    public void addTaskForEmployee(String description, int employeeId) {
        String sql = "INSERT INTO tasks (description, employee_id) VALUES (?, ?)";
        System.out.printf("\n=== ДОДАВАННЯ ЗАВДАННЯ ДЛЯ СПІВРОБІТНИКА (ID: %d) ===%n", employeeId);
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, description);
            pstmt.setInt(2, employeeId);
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Завдання успішно додано: \"" + description + "\"");
            }
        } catch (SQLException e) {
            System.err.println("Не вдалося додати завдання (перевірте існування ID співробітника): " + e.getMessage());
        }
    }

    public void printTasksByEmployee(int employeeId) {
        String sql = """
                SELECT t.task_id, t.description, e.last_name, e.first_name
                FROM tasks t
                JOIN employees e ON t.employee_id = e.employee_id
                WHERE e.employee_id = ?
                """;
        System.out.printf("\n=== ЗАВДАННЯ СПІВРОБІТНИКА (ID: %d) ===%n", employeeId);
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, employeeId);
            try (ResultSet rs = pstmt.executeQuery()) {
                boolean found = false;
                while (rs.next()) {
                    found = true;
                    System.out.printf("Завдання #%d: %s (Виконавець: %s %s)%n",
                            rs.getInt("task_id"),
                            rs.getString("description"),
                            rs.getString("last_name"),
                            rs.getString("first_name"));
                }
                if (!found) {
                    System.out.println("Для цього співробітника завдань не знайдено.");
                }
            }
        } catch (SQLException e) {
            System.err.println("Помилка отримання завдань співробітника: " + e.getMessage());
        }
    }

    public void deleteEmployee(int employeeId) {
        String sql = "DELETE FROM employees WHERE employee_id = ?";
        System.out.printf("\n=== ВИДАЛЕННЯ СПІВРОБІТНИКА (ID: %d) ===%n", employeeId);
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, employeeId);
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Співробітника з ID " + employeeId + " (та його завдання) успішно видалено.");
            } else {
                System.out.println("Співробітника з ID " + employeeId + " не знайдено.");
            }
        } catch (SQLException e) {
            System.err.println("Помилка при видаленні співробітника: " + e.getMessage());
        }
    }
}
