public class Intern extends Employee {

    public Intern(String name, int employeeID, double salary) {
        super(name, employeeID, salary);
    }

    public void attendTraining() {
        System.out.println("Attending training");
    }

    public void submitReport() {
        System.out.println("Report submitted");
    }
}