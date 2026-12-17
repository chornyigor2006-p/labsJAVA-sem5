public class Main {
    public static void main(String[] args) {
        DatabaseConnection dbConnection = new DatabaseConnection();
        CompanyRepository repository = new CompanyRepository(dbConnection);

        repository.printAllEmployees();

        repository.printAllTasks();

        repository.printEmployeesByDepartment(1);

        repository.addTaskForEmployee("Налаштувати CI/CD пайплайн", 2);

        repository.printTasksByEmployee(2);

        repository.deleteEmployee(4);
        repository.printAllEmployees();
    }
}
