public class Manager extends Employee {

    public Manager(String name, int employeeID, double salary) {
        super(name, employeeID, salary);
    }

    public void assignTask(String task) {
        System.out.println("Task assigned: " + task);
    }

    public void approveLeave(String employee) {
        System.out.println("Leave approved for " + employee);
    }
}