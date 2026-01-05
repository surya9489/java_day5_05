package assignment4;

abstract class Employee {
    int id;
    String name;

    abstract double calculateSalary();
}

class FullTimeEmployee extends Employee {
    double salary;

    double calculateSalary() {
        return salary;
    }
}

class PartTimeEmployee extends Employee {
    int hours;
    double rate;

    double calculateSalary() {
        return hours * rate;
    }
}

public class Employee_details {
    public static void main(String[] args) {

        FullTimeEmployee f = new FullTimeEmployee();
        f.id = 1;
        f.name = "Surya";
        f.salary = 35000;

        PartTimeEmployee p = new PartTimeEmployee();
        p.id = 2;
        p.name = "Prakash";
        p.hours = 10;
        p.rate = 800;

        System.out.println(f.calculateSalary());
        System.out.println(p.calculateSalary());
    }
}
