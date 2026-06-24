class Employee {
    // Instance variables
    private int employeeId;
    private String name;
    private double salary;

    // Static variable to track the total number of employees
    private static int employeeCount = 0;

    // Constructor to initialize employee details
    public Employee(int employeeId, String name, double salary) {
        this.employeeId = employeeId;
        this.name = name;
        this.salary = salary;
        // Increment employeeCount every time a new object is created
        employeeCount++;
    }

    // Instance method to display individual employee details
    public void displayEmployee() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println(); // Prints a blank line for clean formatting
    }

    // Static method to display the total number of employees
    public static void displayEmployeeCount() {
        System.out.println("Total Employees: " + employeeCount);
    }

    // Main method to execute the program
    public static void main(String[] args) {
        // Creating three employee objects
        Employee emp1 = new Employee(101, "Alice", 50000.0);
        Employee emp2 = new Employee(102, "Bob", 60000.0);
        Employee emp3 = new Employee(103, "Charlie", 55000.0);

        // Displaying the details of each employee
        emp1.displayEmployee();
        emp2.displayEmployee();
        emp3.displayEmployee();

        // Displaying the total employee count using the static method
        Employee.displayEmployeeCount();
    }
}