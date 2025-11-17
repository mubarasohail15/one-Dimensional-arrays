public class LabTask3 {

    public static void main(String[] args) {
        int original[] = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int reversed[] = new int[original.length];

        int j = 0;
        for (int i = original.length - 1; i >= 0; i--) {
            reversed[j] = original[i];
            j++;
        }

        System.out.println("Original Array:");
        for (int i = 0; i < original.length; i++) {
            System.out.print(original[i] + " ");
        }

        System.out.println("\nReversed Array:");
        for (int i = 0; i < reversed.length; i++) {
            System.out.print(reversed[i] + " ");
        }
    }
}
