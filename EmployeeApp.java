public class EmployeeApp {
    public static void main(String[] args) {
        // Create the 5 employee objects to hold the data
        // employee4 and employee5 have invalid salaries since they are not within the range 0 to 90000
        Employee employee1 = new Employee("Susan Meyers", 47899, "Accounting", "VP", 89000);
        Employee employee2 = new Employee("Mark Jones", 39119, "IT", "Programmer", 67000);
        Employee employee3 = new Employee("Joy Rogers", 81774, "Manufacturing", "Engineer", 66000);
        Employee employee4 = new Employee("John Doe", 55555, "Sales", "Representative", -35000);
        Employee employee5 = new Employee("James Blue", 44444, "IT", "CTO", 123000);

        // Print table headers
        System.out.println("Name\t\t\tID Number\tDepartment\t\tPosition\t\tSalary");

        // Print a line separator
        System.out.println("-------------------------------------------------------------------------------");

        // Display the data for each employee using tabs for spacing
        System.out.println(employee1.getName() + "\t" + employee1.getIdNumber() + "\t\t"
                + employee1.getDepartment() + "\t\t" + employee1.getPosition() + "\t\t\t\t" + employee1.getSalary());
        System.out.println(employee2.getName() + "\t\t" + employee2.getIdNumber() + "\t\t"
                + employee2.getDepartment() + "\t\t\t\t" + employee2.getPosition() + "\t\t" + employee2.getSalary());
        System.out.println(employee3.getName() + "\t\t" + employee3.getIdNumber() + "\t\t"
                + employee3.getDepartment() + "\t" + employee3.getPosition() + "\t\t" + employee3.getSalary());
        System.out.println(employee4.getName() + "\t\t" + employee4.getIdNumber() + "\t\t"
                + employee4.getDepartment() + "\t\t\t" + employee4.getPosition() + "\t" + employee4.getSalary());
        System.out.println(employee5.getName() + "\t\t" + employee5.getIdNumber() + "\t\t"
                + employee5.getDepartment() + "\t\t\t\t" + employee5.getPosition() + "\t\t\t\t" + employee5.getSalary());
        
// end main and end class EmployeeApp
    }
}
