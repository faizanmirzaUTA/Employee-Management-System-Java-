public class Employee {
    // create public class employee and the 5 fields
    private String name;
    private int idNumber;
    private String department;
    private String position;
    private double salary;

    // Constructor for name, id number, department, position, and salary
    public Employee(String name, int idNumber, String department, String position, double salary) {
        this.name = name;
        this.department = department;
        this.position = position;
        this.idNumber = idNumber;

        // determine whether the salary is between 0.0 and 90,000, if not set salary to 0.0
        if (salary >= 0.0 && salary <= 90000) {
            this.salary = salary;
        }
        else {
            this.salary = 0.0;
        }
    }

    // Constructor that accept name and id number, and assign empty strings, and set salary to 0.0
    public Employee(String name, int idNumber) {
        this.name = name;
        this.idNumber = idNumber;
        this.department = "";
        this.position = "";
        this.salary = 0.0;
    }

    // No-arg constructor that assigns empty strings, and assigns 0 to id number and salary fields
    public Employee() {
        this.name = "";
        this.department = "";
        this.position = "";
        this.idNumber = 0;
        this.salary = 0;
    }

    // set employee's name
    public void setName(String name) {
        this.name = name;
    }

    // get employee's name
    public String getName() {
        return name;
    }

    // set id number
    public void setIdNumber(int idNumber) {
        this.idNumber = idNumber;
    }

    // get id number
    public int getIdNumber () {
        return idNumber;
    }

    // set department
    public void setDepartment(String department) {
        this.department = department;
    }

    // get department
    public String getDepartment () {
        return department;
    }

    // set employee position
    public void setPosition(String position) {
        this.position = position;
    }

    // get employee position
    public String getPosition () {
        return position;
    }

    // set Employee's annual salary
    public void setSalary(double salary) {
        if (salary >= 0.0 && salary <= 90000) {
            this.salary = salary;
        }
        else {
            this.salary = 0.0;
        }
    }

    // get Employee's annual salary
    public double getSalary() {
        return salary;
    }

    // Override the toString() method
    @Override
    public String toString() {
        return "Employee[Name=" + getName() + ", ID Number=" + getIdNumber() + ", Department="
                + getDepartment() + ", Position=" + getPosition() + ", Salary=" + getSalary() + "]";
    }
}

