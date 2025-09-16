import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {
        //Initialize list of employees
        Employee employee = new Employee(1,12,3,"Haider","Azam", 0.2);
        System.out.println("Hello, my name is " + employee.getName());
        LinkedList<Employee> employees = new LinkedList<Employee>();
        int n=10;
        for( int i = 0; i < n; i++ ){
            employees.add(new Employee(i,30,i*5,"Haider","Azam", 0.2));
        }

        int totalSalary=0;

        for (Employee emp : employees) {
            int salary = emp.getTotalSalary();
            totalSalary+=salary;
            System.out.println("Name: " + emp.getName() + " Salary: " + salary);
        }
        System.out.println("Total Salary: " + totalSalary);
    }
}