package arrays;

import java.util.Scanner;

public class ArrayOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[15];

        System.out.println("Enter 15 integers:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Array values:");
        for (int j : arr) {
            System.out.print(j + " ");
        }
        System.out.println();

        System.out.print("Enter number to search: ");
        int search = sc.nextInt();
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == search) {
                System.out.println("The number found at index " + i);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Number not found in this array.");
        }

        int[] reversed = new int[15];
        for (int i = 0; i < arr.length; i++) {
            reversed[i] = arr[arr.length - 1 - i];
        }

        System.out.println("Reversed array:");
        for (int num : reversed) {
            System.out.print(num + " ");
        }
        System.out.println();

        int sum = 0, product = 1;
        for (int num : arr) {
            sum += num;
            product *= num;
        }

        System.out.println("Sum of all elements: " + sum);
        System.out.println("Product of all elements: " + product);
    }
}
