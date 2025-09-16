public class Employee {
    private int id;
    private int salary;
    private int complement;
    private String firstName;
    private String lastName;
    private double taxRate;

    public Employee(int id, int salary, int complement, String firstName, String lastName, double taxRate) {
        this.id = id;
        this.salary = salary;
        this.complement = complement;
        this.firstName = firstName;
        this.lastName = lastName;
        this.taxRate = taxRate;
    }

    //Setters
    public void setId(int id) {
        this.id = id;
    }
    public void setName(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }
    public void setSalary(int salary) {
        this.salary = salary;
    }
    public void setComplement(int complement) {
        this.complement = complement;
    }
    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    //Getters
    public int getId() {
        return id;
    }
    public String getName() {
        return firstName + " " + lastName;
    }
    public int getSalary() {
        return salary;
    }
    public int getComplement() {
        return complement;
    }
    public double getTaxRate() {
        return taxRate;
    }
    public int getTotalSalary() {
        return (int) ((1-taxRate) * (salary + complement));
    }

    // Your program begins with a call to main()
    public static void main(String[] args)
    {
        // Prints "Hello, World" to the terminal window.
        System.out.println("Hello, World");
    }
}