import java.util.Scanner;

public class StudentGradeCalculator {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("=========================================");
        System.out.println("      Student Grade Calculator          ");
        System.out.println("=========================================");

        // Ask how many subjects the student has
        System.out.print("How many subjects do you have? ");
        int numberOfSubjects = input.nextInt();
        input.nextLine(); // clear leftover newline

        int totalMarks = 0;

        // Loop through each subject and collect marks
        for (int i = 1; i <= numberOfSubjects; i++) {
            System.out.print("Enter marks for Subject " + i + " (out of 100): ");
            int marks = input.nextInt();

            // Basic validation — marks should be between 0 and 100
            if (marks < 0 || marks > 100) {
                System.out.println("Invalid marks! Please enter a value between 0 and 100.");
                i--; // ask the same subject again
                continue;
            }

            totalMarks += marks;
        }

        // Calculate the average percentage
        double average = (double) totalMarks / numberOfSubjects;

        // Decide the grade based on the average
        String grade = findGrade(average);

        // Show the final results
        System.out.println("\n========== RESULT ==========");
        System.out.println("Total Marks     : " + totalMarks + " / " + (numberOfSubjects * 100));
        System.out.printf("Average Score   : %.2f%%\n", average);
        System.out.println("Grade Achieved  : " + grade);
        System.out.println("============================");

        // A small message based on the grade
        if (average >= 75) {
            System.out.println("Excellent work! Keep it up!");
        } else if (average >= 50) {
            System.out.println("Good job! A little more effort and you'll do great.");
        } else {
            System.out.println("Don't give up! Study harder and you'll improve.");
        }

        input.close();
    }

    // This method returns the grade letter based on average percentage
    static String findGrade(double average) {
        if (average >= 90) {
            return "A+ (Outstanding)";
        } else if (average >= 80) {
            return "A  (Excellent)";
        } else if (average >= 70) {
            return "B  (Very Good)";
        } else if (average >= 60) {
            return "C  (Good)";
        } else if (average >= 50) {
            return "D  (Pass)";
        } else {
            return "F  (Fail)";
        }
    }
}
