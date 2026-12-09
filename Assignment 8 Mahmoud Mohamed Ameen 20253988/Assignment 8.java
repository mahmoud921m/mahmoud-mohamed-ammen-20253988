package javaapplication86;

public class Employee {
    private int employeeId;
    private String name;
    private double basicSalary;

    public Employee(int employeeId, String name, double basicSalary) {
        this.employeeId = employeeId;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public void setBasicSalary(double basicSalary) {
        this.basicSalary = basicSalary;
    }

    public double calculateSalary() {
        return basicSalary;
    }

    public double calculateSalary(double bonus) {
        return calculateSalary() + bonus;
    }

    public void displayInfo() {
        System.out.println("Employee ID: " + employeeId + ", Name: " + name + ", Basic Salary: " + basicSalary + " EGP");
    }

    @Override
    public String toString() {
        return "Employee [ID=" + employeeId + ", Name=" + name + ", Basic Salary=" + basicSalary + " EGP]";
    }
}





package javaapplication86;

public class Lecturer extends Employee {
    private String specialization;
    private int numberOfCourses;

    public Lecturer(int employeeId, String name, double basicSalary, String specialization, int numberOfCourses) {
        super(employeeId, name, basicSalary);
        this.specialization = specialization;
        this.numberOfCourses = numberOfCourses;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public int getNumberOfCourses() {
        return numberOfCourses;
    }

    public void setNumberOfCourses(int numberOfCourses) {
        this.numberOfCourses = numberOfCourses;
    }

    @Override
    public double calculateSalary() {
        return getBasicSalary() + (numberOfCourses * 1000.0);
    }

    @Override
    public void displayInfo() {
        System.out.println("Lecturer -> ID: " + getEmployeeId()
                + ", Name: " + getName()
                + ", Specialization: " + specialization
                + ", Courses: " + numberOfCourses
                + ", Basic Salary: " + getBasicSalary() + " EGP");
    }

    @Override
    public String toString() {
        return "Lecturer [ID=" + getEmployeeId()
                + ", Name=" + getName()
                + ", Specialization=" + specialization
                + ", Number of Courses=" + numberOfCourses
                + ", Total Salary=" + calculateSalary() + " EGP]";
    }
}






package javaapplication86;

public class AdministrativeEmployee extends Employee {
    private String department;
    private int workingHours;

    public AdministrativeEmployee(int employeeId, String name, double basicSalary, String department, int workingHours) {
        super(employeeId, name, basicSalary);
        this.department = department;
        this.workingHours = workingHours;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public int getWorkingHours() {
        return workingHours;
    }

    public void setWorkingHours(int workingHours) {
        this.workingHours = workingHours;
    }

    @Override
    public double calculateSalary() {
        return getBasicSalary() + (workingHours * 50.0);
    }

    @Override
    public void displayInfo() {
        System.out.println("Administrative Employee -> ID: " + getEmployeeId()
                + ", Name: " + getName()
                + ", Department: " + department
                + ", Working Hours: " + workingHours
                + ", Basic Salary: " + getBasicSalary() + " EGP");
    }

    @Override
    public String toString() {
        return "AdministrativeEmployee [ID=" + getEmployeeId()
                + ", Name=" + getName()
                + ", Department=" + department
                + ", Working Hours=" + workingHours
                + ", Total Salary=" + calculateSalary() + " EGP]";
    }
}






package javaapplication86;

public class JavaApplication86 {

    public static void main(String[] args) {
        Lecturer lecturer = new Lecturer(101, "Dr. Ahmed Ali", 12000.0, "Computer Science", 3);
        AdministrativeEmployee adminEmp = new AdministrativeEmployee(201, "Mona Hassan", 8000.0, "HR", 20);

        lecturer.displayInfo();
        adminEmp.displayInfo();

        System.out.println("Lecturer Total Salary: " + lecturer.calculateSalary() + " EGP");
        System.out.println("Administrative Employee Total Salary: " + adminEmp.calculateSalary() + " EGP");

        System.out.println("Lecturer Salary with 1500 Bonus: " + lecturer.calculateSalary(1500.0) + " EGP");
        System.out.println("Administrative Employee Salary with 500 Bonus: " + adminEmp.calculateSalary(500.0) + " EGP");

        System.out.println(lecturer);
        System.out.println(adminEmp);

        Employee empRef = lecturer;
        System.out.println("Salary via Employee reference (Lecturer): " + empRef.calculateSalary() + " EGP");
    }
}