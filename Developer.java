public class Developer extends Employee {

    public Developer(String name, int employeeID, double salary) {
        super(name, employeeID, salary);
    }

    public void writeCode() {
        System.out.println("Writing code");
    }

    public void fixBug() {
        System.out.println("Fixing bug");
    }
}