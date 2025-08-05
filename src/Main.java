import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        String idStr;
        do {
            System.out.print("Enter Employee ID: ");
            idStr = sc.nextLine();
            if (!EmployeeUtils.validateID(idStr)) {
                System.out.println("Invalid ID! ID must be numeric and length 5.");
            }
        } while (!EmployeeUtils.validateID(idStr));
        int id = Integer.parseInt(idStr);

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        Employee emp = new Employee(id, name, department);

        System.out.println("\nEmployee Info:");
        emp.showDetails();
        System.out.println("Valid ID: " + EmployeeUtils.validateID(idStr));
        System.out.println();

        TrainingModule tm = new TrainingModule("Java Basics", 10);
        emp.setTrainingModule(tm);
        emp.showTrainingModule();
        System.out.println();

        emp.calculateBonus(5000);
        emp.calculateBonus(5000, 5);
        System.out.println();

        String original = "Welcome to HDFC Life";
        System.out.println("Original: " + original);
        System.out.println("Reversed: " + StringAnalyzer.reverseSentence(original));
        System.out.println();

        StringAnalyzer.printStringComparison();
        System.out.println();

        int[] scores = {78, 90, 67, 82, 85};
        System.out.print("Scores: ");
        int sum = 0, max = scores[0], min = scores[0];
        for (int score : scores) {
            System.out.print(score + " ");
            sum += score;
            if (score > max) max = score;
            if (score < min) min = score;
        }
        double average = (double) sum / scores.length;
        System.out.printf("\nAverage: %.1f | Max: %d | Min: %d\n", average, max, min);
        System.out.println();

        System.out.println("Multiplication Table:");
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                System.out.print(i * j + " ");
            }
            System.out.println();
        }
        System.out.println();


        int sumOfArgs = 0;

        for(String arg : args){
            sumOfArgs += Integer.parseInt(arg);
        }
        System.out.println("Sum: " +sumOfArgs);
        sc.close();
    }
}