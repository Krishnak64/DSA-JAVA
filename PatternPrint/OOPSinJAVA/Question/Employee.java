public class Employee{
  public static void main(String[] args) {
      EmployeeOperation emp = new EmployeeOperation(50000, "John Doe", "Software Engineer");
      emp.displayDetails(); // Display initial details
      emp.updateSalary(60000); // Update salary
      System.out.println("Updated Salary: $" + emp.salary); // Display updated salary
  }
}

class EmployeeDetails{
  int salary;
  String name;
  String jobTitle;

  // Constructor to initialize employee details
  public EmployeeDetails(int salary, String name, String jobTitle) {
    this.salary = salary;
    this.name = name;
    this.jobTitle = jobTitle;
  }

}

class EmployeeOperation extends EmployeeDetails{
    
    public EmployeeOperation(int salary, String name, String jobTitle) {
    super(salary, name, jobTitle);
  }

  public void displayDetails() {
    System.out.println("Employee Name: " + name);
    System.out.println("Job Title: " + jobTitle);
    System.out.println("Salary: $" + salary);
  }
  public int updateSalary(int newSalary) {
    this.salary = newSalary;
    return salary;
  }

} 