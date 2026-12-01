import java.util.Scanner;
import java.util.Arrays;

public class ArrayPrograms {
    static Scanner sc = new Scanner(System.in);

    static int[] readArray() {
        System.out.print("Enter array size: ");
        int size = sc.nextInt();
        int[] arr = new int[size];
        System.out.println("Enter " + size + " elements:");
        for (int i = 0; i < size; i++) arr[i] = sc.nextInt();
        return arr;
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\nBASIC ARRAY PROGRAMS");
            System.out.println("1. Accept and display 10 elements");
            System.out.println("2. Sum of array elements");
            System.out.println("3. Largest element");
            System.out.println("4. Smallest element");
            System.out.println("5. Count even and odd elements");
            System.out.println("6. Search for an element");
            System.out.println("7. Reverse an array");
            System.out.println("8. Sort in ascending order");
            System.out.println("9. Second-largest distinct element");
            System.out.println("10. Remove duplicate elements");
            System.out.println("0. Exit");
            System.out.print("Enter question number: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    int[] ten = new int[10];
                    System.out.println("Enter 10 elements:");
                    for (int i = 0; i < 10; i++) ten[i] = sc.nextInt();
                    System.out.println("Array: " + Arrays.toString(ten));
                    break;
                case 2:
                    int[] arr = readArray();
                    int sum = 0;
                    for (int value : arr) sum += value;
                    System.out.println("Sum: " + sum);
                    break;
                case 3:
                    arr = readArray();
                    if (arr.length == 0) System.out.println("Array is empty");
                    else {
                        int largest = arr[0];
                        for (int value : arr) if (value > largest) largest = value;
                        System.out.println("Largest: " + largest);
                    }
                    break;
                case 4:
                    arr = readArray();
                    if (arr.length == 0) System.out.println("Array is empty");
                    else {
                        int smallest = arr[0];
                        for (int value : arr) if (value < smallest) smallest = value;
                        System.out.println("Smallest: " + smallest);
                    }
                    break;
                case 5:
                    arr = readArray();
                    int even = 0, odd = 0;
                    for (int value : arr) {
                        if (value % 2 == 0) even++;
                        else odd++;
                    }
                    System.out.println("Even: " + even + ", Odd: " + odd);
                    break;
                case 6:
                    arr = readArray();
                    System.out.print("Enter element to search: ");
                    int target = sc.nextInt(), index = -1;
                    for (int i = 0; i < arr.length; i++) if (arr[i] == target) { index = i; break; }
                    if (index == -1) System.out.println("Element not found");
                    else System.out.println("Element found at index: " + index);
                    break;
                case 7:
                    arr = readArray();
                    for (int i = 0; i < arr.length / 2; i++) {
                        int temp = arr[i];
                        arr[i] = arr[arr.length - 1 - i];
                        arr[arr.length - 1 - i] = temp;
                    }
                    System.out.println("Reversed array: " + Arrays.toString(arr));
                    break;
                case 8:
                    arr = readArray();
                    for (int i = 0; i < arr.length - 1; i++) {
                        for (int j = 0; j < arr.length - 1 - i; j++) {
                            if (arr[j] > arr[j + 1]) {
                                int temp = arr[j]; arr[j] = arr[j + 1]; arr[j + 1] = temp;
                            }
                        }
                    }
                    System.out.println("Sorted array: " + Arrays.toString(arr));
                    break;
                case 9:
                    arr = readArray();
                    if (arr.length < 2) System.out.println("At least two elements are required");
                    else {
                        int max = Integer.MIN_VALUE, second = Integer.MIN_VALUE;
                        for (int value : arr) {
                            if (value > max) { second = max; max = value; }
                            else if (value > second && value != max) second = value;
                        }
                        if (second == Integer.MIN_VALUE) System.out.println("No second-largest distinct element");
                        else System.out.println("Second largest: " + second);
                    }
                    break;
                case 10:
                    arr = readArray();
                    int[] unique = new int[arr.length];
                    int count = 0;
                    for (int value : arr) {
                        boolean found = false;
                        for (int i = 0; i < count; i++) if (unique[i] == value) found = true;
                        if (!found) unique[count++] = value;
                    }
                    System.out.println("Array without duplicates: " + Arrays.toString(Arrays.copyOf(unique, count)));
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
