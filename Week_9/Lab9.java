class Person {
    protected String name;
    protected String address;

    Person() {
        name = "Unknown";
        address = "Unknown";
    }

    Person(String name, String address) {
        this.name = name;
        this.address = address;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Address: " + address);
    }
}

class Employee extends Person {
    protected int Emp_no;
    protected double pay;
    protected double house_rent;     // percentage
    protected double medical_allow;  // percentage

    Employee() {
        super();
        Emp_no = 0;
        pay = 0;
        house_rent = 0;
        medical_allow = 0;
    }

    Employee(String name, String address, int Emp_no, double pay,
             double house_rent, double medical_allow) {
        super(name, address);
        this.Emp_no = Emp_no;
        this.pay = pay;
        this.house_rent = house_rent;
        this.medical_allow = medical_allow;
    }

    double calcSalary() {
        return pay + (house_rent / 100) * pay + (medical_allow / 100) * pay;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Emp No: " + Emp_no);
        System.out.println("Basic Pay: " + pay);
        System.out.println("House Rent: " + house_rent + "%");
        System.out.println("Medical Allowance: " + medical_allow + "%");
    }
}

class Faculty extends Employee {
    protected String designation;
    protected String department;
    protected int years_of_education;

    Faculty() {
        super();
        designation = "Unknown";
        department = "Unknown";
        years_of_education = 0;
    }

    Faculty(String name, String address, int Emp_no, double pay,
            double house_rent, double medical_allow, String designation,
            String department, int years_of_education) {
        super(name, address, Emp_no, pay, house_rent, medical_allow);
        this.designation = designation;
        this.department = department;
        this.years_of_education = years_of_education;
    }

    @Override
    double calcSalary() {
        double amount = 0;
        if (years_of_education == 16) {
            amount = 1500;
        } else if (years_of_education == 18) {
            amount = 2000;
        } else if (years_of_education > 18) {
            amount = 3000;
        }
        return super.calcSalary() + amount;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Designation: " + designation);
        System.out.println("Department: " + department);
        System.out.println("Years of Education: " + years_of_education);
    }
}

public class Main {
    public static void main(String[] args) {
        Employee e = new Employee("Ali", "Lahore", 101, 50000, 20, 10);
        System.out.println("--- Employee ---");
        e.display();
        System.out.println("Salary: " + e.calcSalary());

        Faculty f = new Faculty("Sara", "Lahore", 102, 80000, 20, 10,
                "Lecturer", "Computer Engineering", 18);
        System.out.println("\n--- Faculty ---");
        f.display();
        System.out.println("Salary: " + f.calcSalary());

        Faculty d = new Faculty();
        System.out.println("\n--- Default Faculty ---");
        d.display();
        System.out.println("Salary: " + d.calcSalary());
    }
}
