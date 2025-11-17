public class LabTask2 {

    // Function modifies the array values
    static void modify(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            arr[i] = arr[i] * 3;
        }
    }

    public static void main(String[] args) {
        int array[] = {2, 4, 6, 8, 10, 12, 14, 16, 18, 20};

        // Pass array to modify()
        modify(array);

        System.out.println("Array after multiplying each element by 3:");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
    }
}
