public class Employee {

    // fields
    private int id;
    private String name;
    private String dept;
    private double salary;

    // constructor - values set cheyyadaniki
    public Employee(int id, String name, String dept, double salary) {
        this.id = id;
        this.name = name;
        this.dept = dept;
        this.salary = salary;
    }

    // getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDept() { return dept; }
    public void setDept(String dept) { this.dept = dept; }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    // salary * 12 return chestundi
    public double calculateAnnualSalary() {
        return salary * 12;
    }

    // bonus tho annual salary
    public double calculateAnnualSalary(double bonus) {
        return (salary * 12) + bonus;
    }

    // employee info print chestundi
    public void displayDetails() {
        System.out.println(toString());
    }

    // object print chesthe meaningful output vasthundi
    @Override
    public String toString() {
        return "ID: " + id +
               ", Name: " + name +
               ", Department: " + dept +
               ", Salary: " + salary;
    }

    // testing
    public static void main(String[] args) {
        Employee emp = new Employee(101, "Shalana", "Software", 45000.0);
        emp.displayDetails();
        System.out.println("Annual Salary: " + emp.calculateAnnualSalary());
        System.out.println("Annual Salary with Bonus: " + emp.calculateAnnualSalary(5000));
    }
}