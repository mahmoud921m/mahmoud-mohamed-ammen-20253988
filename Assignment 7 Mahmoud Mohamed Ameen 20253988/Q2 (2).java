package javaapplication78;

public class Employee {
    private String employeeName;
    private int employeeID;
    private double salary;

    public Employee() {
        employeeName = "";
        employeeID = 0;
        salary = 0;
    }

    public Employee(String employeeName, int employeeID, double salary) {
        this.employeeName = employeeName;
        this.employeeID = employeeID;
        this.salary = salary;
    }

    public void increaseSalary(double percentage) {
        salary = salary + (salary * percentage / 100);
    }

    public boolean isHighSalary() {
        return salary > 10000;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public int getEmployeeID() {
        return employeeID;
    }

    public double getSalary() {
        return salary;
    }
}


package javaapplication78;

import java.util.Scanner;

public class JavaApplication78 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of employees: ");
        int n = input.nextInt();

        Employee[] employees = new Employee[n];

        for (int i = 0; i < n; i++) {
            input.nextLine();

            System.out.print("Enter employee name: ");
            String name = input.nextLine();

            System.out.print("Enter employee ID: ");
            int id = input.nextInt();

            System.out.print("Enter salary: ");
            double salary = input.nextDouble();

            employees[i] = new Employee(name, id, salary);
        }

        employees[0].increaseSalary(10);

        for (int i = 0; i < n; i++) {
            System.out.println("Name: " + employees[i].getEmployeeName());
            System.out.println("ID: " + employees[i].getEmployeeID());
            System.out.println("Salary: " + employees[i].getSalary());
            System.out.println("High Salary: " + employees[i].isHighSalary());
        }

        input.close();
    }
}