import java.util.*;

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        String[] names = new String[n];
        int[] marks = new int[n];

        for (int i = 0; i < n; i++) {
            sc.nextLine();
            System.out.print("Enter student name: ");
            names[i] = sc.nextLine();

            System.out.print("Enter marks: ");
            marks[i] = sc.nextInt();
        }

        int total = 0;
int highest = marks[0];
int lowest = marks[0];

for (int i = 0; i < n; i++) {
    total += marks[i];

    if (marks[i] > highest) {
        highest = marks[i];
    }

    if (marks[i] < lowest) {
        lowest = marks[i];
    }
}

double average = (double) total / n;

System.out.println("\n----- Student Report -----");

for (int i = 0; i < n; i++) {
    String grade;

if (marks[i] >= 90) {
    grade = "A";
} else if (marks[i] >= 75) {
    grade = "B";
} else if (marks[i] >= 60) {
    grade = "C";
} else {
    grade = "D";
}

System.out.println("Name: " + names[i] + " | Marks: " + marks[i] + " | Grade: " + grade);
}

System.out.println("\nAverage Marks: " + average);
System.out.println("Highest Marks: " + highest);
System.out.println("Lowest Marks: " + lowest);

    }
}