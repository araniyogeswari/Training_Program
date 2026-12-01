import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class ArrayPrograms {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\nSECTION 7 - ARRAY PROGRAMS");
            System.out.println("1. Sum of elements at even indexes");
            System.out.println("2. Average of positive numbers");
            System.out.println("3. Count zero elements");
            System.out.println("4. Copy an array");
            System.out.println("5. Merge two arrays");
            System.out.println("6. Frequency of an element");
            System.out.println("7. Find duplicate elements");
            System.out.println("8. Rotate array left by one position");
            System.out.println("9. Common elements");
            System.out.println("10. Separate positive and negative elements");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1 -> sumEvenIndexes();
                case 2 -> averagePositive();
                case 3 -> countZeros();
                case 4 -> copyArray();
                case 5 -> mergeArrays();
                case 6 -> frequency();
                case 7 -> duplicates();
                case 8 -> rotateLeft();
                case 9 -> commonElements();
                case 10 -> separatePositiveNegative();
                case 0 -> { return; }
                default -> System.out.println("Invalid choice");
            }
        }
    }

    static int[] readArray() {
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        if (n < 0) n = 0;
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            a[i] = sc.nextInt();
        }
        return a;
    }

    static void sumEvenIndexes() {
        int[] a = readArray();
        int sum = 0;
        for (int i = 0; i < a.length; i += 2) sum += a[i];
        System.out.println("Sum at even indexes (0, 2, 4, ...) = " + sum);
    }

    static void averagePositive() {
        int[] a = readArray();
        int sum = 0, count = 0;
        for (int value : a) if (value > 0) { sum += value; count++; }
        if (count == 0) System.out.println("No positive elements");
        else System.out.println("Average of positive numbers = " + (sum / (double) count));
    }

    static void countZeros() {
        int[] a = readArray();
        int count = 0;
        for (int value : a) if (value == 0) count++;
        System.out.println("Number of zero elements = " + count);
    }

    static void copyArray() {
        int[] a = readArray();
        int[] copy = Arrays.copyOf(a, a.length);
        System.out.println("Copied array = " + Arrays.toString(copy));
    }

    static void mergeArrays() {
        System.out.println("First array:");
        int[] a = readArray();
        System.out.println("Second array:");
        int[] b = readArray();
        int[] merged = Arrays.copyOf(a, a.length + b.length);
        System.arraycopy(b, 0, merged, a.length, b.length);
        System.out.println("Merged array = " + Arrays.toString(merged));
    }

    static void frequency() {
        int[] a = readArray();
        System.out.print("Enter element to search: ");
        int target = sc.nextInt(), count = 0;
        for (int value : a) if (value == target) count++;
        System.out.println("Frequency = " + count);
    }

    static void duplicates() {
        int[] a = readArray();
        Set<Integer> seen = new LinkedHashSet<>();
        Set<Integer> duplicates = new LinkedHashSet<>();
        for (int value : a) if (!seen.add(value)) duplicates.add(value);
        if (duplicates.isEmpty()) System.out.println("No duplicate elements");
        else System.out.println("Duplicate elements = " + duplicates);
    }

    static void rotateLeft() {
        int[] a = readArray();
        if (a.length > 0) {
            int first = a[0];
            for (int i = 0; i < a.length - 1; i++) a[i] = a[i + 1];
            a[a.length - 1] = first;
        }
        System.out.println("Array after left rotation = " + Arrays.toString(a));
    }

    static void commonElements() {
        System.out.println("First array:");
        int[] a = readArray();
        System.out.println("Second array:");
        int[] b = readArray();
        Set<Integer> second = new LinkedHashSet<>();
        for (int value : b) second.add(value);
        Set<Integer> common = new LinkedHashSet<>();
        for (int value : a) if (second.contains(value)) common.add(value);
        System.out.println("Common elements = " + common);
    }

    static void separatePositiveNegative() {
        int[] a = readArray();
        int positiveCount = 0, negativeCount = 0;
        for (int value : a) {
            if (value > 0) positiveCount++;
            else if (value < 0) negativeCount++;
        }
        int[] positive = new int[positiveCount];
        int[] negative = new int[negativeCount];
        int p = 0, n = 0;
        for (int value : a) {
            if (value > 0) positive[p++] = value;
            else if (value < 0) negative[n++] = value;
        }
        System.out.println("Positive elements = " + Arrays.toString(positive));
        System.out.println("Negative elements = " + Arrays.toString(negative));
        System.out.println("Zero elements are excluded from both arrays");
    }
}
