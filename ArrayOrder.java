import java.util.Scanner;

public class ArrayOrder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[5];

        // Reading array elements
        System.out.println("Enter 5 array elements:");
        for (int i = 0; i < 5; i++) {
            arr[i] = sc.nextInt();
        }

        // Displaying array elements
        System.out.println("Array elements are:");
        for (int i = 0; i < 5; i++) {
            System.out.print(arr[i] + " ");
        }

        // Printing array in reverse order
        System.out.println("\nArray in reverse order:");
        for (int i = 4; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}