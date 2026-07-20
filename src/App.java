import java.util.*;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a whole number.");
            scanner.next();
            System.out.print("Enter number of students: ");
        }
        int count = scanner.nextInt();
        scanner.nextLine();

        if (count <= 0) {
            System.out.println("Number of students must be at least 1.");
            scanner.close();
            return;
        }

        String[] names = new String[count];
        int[] scores = new int[count];

        for (int i = 0; i < count; i++) {
            System.out.print("Enter name: ");
            names[i] = scanner.nextLine();

            System.out.print("Enter score (0-100): ");
            while (!scanner.hasNextInt()) {
                System.out.println("Please enter a whole number.");
                scanner.next();
                System.out.print("Enter score (0-100): ");
            }
            scores[i] = scanner.nextInt();
            scanner.nextLine();
        }

        int total = 0;
        int highest = scores[0];
        String topStudents = names[0];
        int passed = 0;
        int failed = 0;

        for (int i = 0; i < count; i++) {
            total += scores[i];

            if (scores[i] >= 60) {
                passed++;
            } else {
                failed++;
            }

            if (scores[i] > highest) {
                highest = scores[i];
                topStudents = names[i];
            } else if (scores[i] == highest) {
                topStudents = topStudents + ", " + names[i];
            }
        }

        double average = (double) total / count;
        boolean below70 = average < 70;

        System.out.println("\n===== GRADE REPORT =====");
        for (int i = 0; i < count; i++) {
            System.out.println(names[i] + " - Score: " + scores[i] + " - Grade: " + getLetterGrade(scores[i]));
        }

        System.out.println("Top Performer(s): " + topStudents);
        System.out.println("Highest Score: " + highest);
        System.out.printf("Class Average: %.2f%n", average);
        System.out.println("Passed Students: " + passed);
        System.out.println("Failed Students: " + failed);
        System.out.println("Average Below 70: " + below70);

        scanner.close();
    }

    public static String getLetterGrade(int score) {
        if (score >= 98) {
            return "A+";
        } else if (score >= 92) {
            return "A";
        } else if (score >= 87) {
            return "B+";
        } else if (score >= 81) {
            return "B";
        } else if (score >= 77) {
            return "C+";
        } else if (score >= 71) {
            return "C";
        } else if (score >= 60) {
            return "D";
        } else {
            return "F";
        }
    }
}