import java.time.Year;
import java.util.Arrays;

class Person {
    protected String name;
    protected int year_of_birth;

    Person(String name, int year_of_birth) {
        this.name = name;
        this.year_of_birth = year_of_birth;
    }

    @Override
    public String toString() {
        return "Name: " + name + ", Year of Birth: " + year_of_birth;
    }
}

class Student extends Person {
    private String studentID;
    private int enrolledSemester;

    Student(String name, int year_of_birth, String studentID, int enrolledSemester) {
        super(name, year_of_birth);
        this.studentID = studentID;
        this.enrolledSemester = enrolledSemester;
    }

    void display() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "Student -> " + super.toString() + ", ID: " + studentID
                + ", Semester: " + enrolledSemester;
    }
}

abstract class Employee extends Person {
    protected String employeeID;
    protected int joiningYear;
    protected String jobTitle;

    Employee(String name, int year_of_birth, String employeeID,
             int joiningYear, String jobTitle) {
        super(name, year_of_birth);
        this.employeeID = employeeID;
        this.joiningYear = joiningYear;
        this.jobTitle = jobTitle;
    }

    int yearsOfService() {
        return Year.now().getValue() - joiningYear;
    }

    abstract int CalcPay();

    @Override
    public String toString() {
        return super.toString() + ", Employee ID: " + employeeID
                + ", Joining Year: " + joiningYear + ", Job Title: " + jobTitle
                + ", Pay: " + CalcPay();
    }
}

class Administration extends Employee {
    Administration(String name, int year_of_birth, String employeeID,
                   int joiningYear, String jobTitle) {
        super(name, year_of_birth, employeeID, joiningYear, jobTitle);
    }

    void setJobTitle(Employee employee, String title) {
        employee.jobTitle = title;
    }

    String getJobTitle(Employee employee) {
        return employee.jobTitle;
    }

    @Override
    int CalcPay() {
        return 5000 * yearsOfService();
    }

    @Override
    public String toString() {
        return "Administration -> " + super.toString();
    }
}

class Faculty extends Employee {
    private String[] List_of_CourseId = {};

    Faculty(String name, int year_of_birth, String employeeID,
            int joiningYear, String jobTitle) {
        super(name, year_of_birth, employeeID, joiningYear, jobTitle);
    }

    void setCourseList(String[] courses) {
        List_of_CourseId = courses;
    }

    String[] getCourseList() {
        return List_of_CourseId;
    }

    @Override
    int CalcPay() {
        return 4000 * yearsOfService();
    }

    @Override
    public String toString() {
        return "Faculty -> " + super.toString()
                + ", Courses: " + Arrays.toString(List_of_CourseId);
    }
}

public class Lab11 {
    public static void main(String[] args) {
        Student s1 = new Student("Ali", 2006, "S01", 2);
        Student s2 = new Student("Sara", 2007, "S02", 2);
        Student s3 = new Student("Ahmed", 2005, "S03", 4);

        Administration admin = new Administration("Bilal", 1990, "A01", 2018, "Clerk");

        Faculty f1 = new Faculty("Hina", 1985, "F01", 2015, "Lecturer");
        Faculty f2 = new Faculty("Usman", 1980, "F02", 2010, "Professor");

        f1.setCourseList(new String[]{"CMPE221", "CMPE221L"});
        f2.setCourseList(new String[]{"CS101"});

        System.out.println("--- Testing functions ---");
        s1.display();
        s2.display();
        s3.display();

        admin.setJobTitle(f1, "Assistant Professor");
        System.out.println("New title of " + f1.name + ": " + admin.getJobTitle(f1));
        System.out.println("Courses of " + f2.name + ": " + Arrays.toString(f2.getCourseList()));
        System.out.println("Admin pay: " + admin.CalcPay());
        System.out.println("Faculty pay: " + f1.CalcPay() + ", " + f2.CalcPay());

        System.out.println("\n--- Polymorphism ---");
        Person[] people = {s1, s2, s3, admin, f1, f2};
        for (Person p : people) {
            System.out.println(p);
        }
    }
}
