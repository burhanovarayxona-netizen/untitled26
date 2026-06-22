package uz.imaan;

public class Employee {
    private String name;
    private double salary;

    public Employee(String name, double salary) {
        this.name = name;
        if (salary >= 0) {
            this.salary = salary;
        } else {
            this.salary = 0;
        }

    }
    public String getName() {
        return name;
    }
    public double getSalary() {
        return salary;
    }
    public void showInfo() {
        System.out.println("name: " + name);
        System.out.println("salary: " + salary);
    }
}