import java.util.Scanner;

public class StudentGrades {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int[] grades = new int[5];
        int sum = 0;

        for(int i = 0; i < grades.length; i++) {
            System.out.println("Enter grade:");
            grades[i] = scanner.nextInt();
            sum += grades[i];
        }

        double average = sum / grades.length;

        System.out.println("Average grade = " + average);
    }
}
