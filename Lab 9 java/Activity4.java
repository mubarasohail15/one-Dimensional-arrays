import java.util.Scanner;

public class Activity4 {

    // Method to input 10 elements
    static void Input(int Array[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 10 elements:");
        for (int i = 0; i < 10; i++) {
            System.out.print("Element " + (i + 1) + ": ");
            Array[i] = sc.nextInt();
        }
    }

    // Method to display array
    static void display(int A[]) {
        System.out.println("Array elements:");
        for (int i = 0; i < 10; i++) {
            System.out.print(A[i] + " ");
        }
        System.out.println();
    }

    // Method to search element
    static void search(int searchkey, int Array[]) {
        for (int i = 0; i < 10; i++) {
            if (Array[i] == searchkey) {
                System.out.println("Element found at location (index): " + i);
                return;
            }
        }
        System.out.println("Element not found.");
    }

    // Method to find largest element
    static int Largest(int Array[]) {
        int max = Array[0];
        for (int i = 1; i < 10; i++) {
            if (Array[i] > max) {
                max = Array[i];
            }
        }
        return max;
    }

    // Method to find smallest element
    static int Smallest(int Array[]) {
        int min = Array[0];
        for (int i = 1; i < 10; i++) {
            if (Array[i] < min) {
                min = Array[i];
            }
        }
        return min;
    }

    // Method to copy data
    static void copydata(int Array[], int copiedArray[]) {
        for (int i = 0; i < 10; i++) {
            copiedArray[i] = Array[i];
        }
        System.out.println("Data copied successfully.");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int Array[] = new int[10];
        int copiedArray[] = new int[10];
        int choice;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Input and Display Array");
            System.out.println("2. Search Element and Location");
            System.out.println("3. Find Largest & Smallest and Adjust Positions");
            System.out.println("4. Copy Data to Another Array");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    Input(Array);
                    display(Array);
                    break;

                case 2:
                    Input(Array); // calling same input method as required
                    System.out.print("Enter element to search: ");
                    int key = sc.nextInt();
                    search(key, Array);
                    break;

                case 3:
                    Input(Array);
                    int largest = Largest(Array);
                    int smallest = Smallest(Array);

                    // place largest at index 0
                    Array[0] = largest;
                    // place smallest at index 9
                    Array[9] = smallest;

                    System.out.println("Largest = " + largest + ", placed at index 0");
                    System.out.println("Smallest = " + smallest + ", placed at index 9");
                    display(Array);
                    break;

                case 4:
                    Input(Array);
                    copydata(Array, copiedArray);
                    System.out.println("Copied Array:");
                    display(copiedArray);
                    break;

                case 5:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);
    }
}
