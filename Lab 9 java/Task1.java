import java.util.Scanner;

public class LabTask1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int responses[] = new int[10];     
        int frequency[] = new int[11];     // index 1–10 for ratings

        System.out.println("Enter ratings from 1 to 10:");

        for (int i = 0; i < 10; i++) {
            System.out.print("Student " + (i + 1) + ": ");
            responses[i] = sc.nextInt();

            // Count frequency
            if (responses[i] >= 1 && responses[i] <= 10) {
                frequency[responses[i]]++;
            } else {
                System.out.println("Invalid rating! Enter between 1–10 only.");
                i--; // ask again
            }
        }

        System.out.println("\nSummary of Ratings:");
        for (int i = 1; i <= 10; i++) {
            System.out.println("Rating " + i + ": " + frequency[i] + " students");
        }
    }
}

