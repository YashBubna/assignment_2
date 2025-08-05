public class Employee {
    private int id;
    private String name;
    private String department;
    private TrainingModule tm;

    public Employee(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    public void showDetails() {
        System.out.println("Name: " + name + " | ID: " + id + " | Department: " + department);
    }

    public void setTrainingModule(TrainingModule tm) {
        this.tm = tm;
    }

    public void showTrainingModule() {
        if (tm != null) {
            System.out.println("Training Module: " + tm.getTitle() + " | Duration: " + tm.getDurationInHrs() + " hrs");
        } else {
            System.out.println("No training module assigned.");
        }
    }

    public void calculateBonus(int base) {
        System.out.println("Bonus (base " + base + "): " + base / 10);
    }

    public void calculateBonus(int base, int rating) {
        System.out.println("Bonus (base " + base + ", rating " + rating + "): " + ((base / 10) * rating / 5));
    }
}
