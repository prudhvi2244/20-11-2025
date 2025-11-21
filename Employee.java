class Employee {

    int id;
    String name;
    double salary;

    Employee() {
        System.out.println("Constructor Invoked");
    }

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + "]";
    }

    @Override
    public int hashCode() {
        return id;
    }

    public static void main(String[] args) {
        Employee emp1 = new Employee(1, "John Doe", 50000);
        Employee emp2 = new Employee(2, "Jane Smith", 60000);
        System.out.println("Employee Object Created: " + emp1.toString());
        System.out.println("HashCode of Employee Object: " + emp1.hashCode());
        System.out.println("HashCode of Employee Object: " + emp2.hashCode());

    }
}