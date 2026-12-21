import java.util.Scanner;

public class ArrayPrograms {

    static void largestSmallest(int[] a) {
        int max = a[0], min = a[0];
        for (int x : a) {
            if (x > max) max = x;
            if (x < min) min = x;
        }
        System.out.println("Largest = " + max + ", Smallest = " + min);
    }

    static void reverse(int[] a) {
        System.out.print("Reversed: ");
        for (int i = a.length - 1; i >= 0; i--) System.out.print(a[i] + " ");
        System.out.println();
    }

    // Bubble sort (works on a copy, so the original array stays unchanged)
    static int[] bubbleSort(int[] original) {
        int[] a = original.clone();
        for (int i = 0; i < a.length - 1; i++) {
            for (int j = 0; j < a.length - 1 - i; j++) {
                if (a[j] > a[j + 1]) {
                    int temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;
                }
            }
        }
        return a;
    }

    static int linearSearch(int[] a, int key) {
        for (int i = 0; i < a.length; i++)
            if (a[i] == key) return i;
        return -1;
    }

    // Array must be sorted
    static int binarySearch(int[] sorted, int key) {
        int low = 0, high = sorted.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (sorted[mid] == key) return mid;
            else if (sorted[mid] < key) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    static void secondLargest(int[] a) {
        int first = Integer.MIN_VALUE, second = Integer.MIN_VALUE;
        for (int x : a) {
            if (x > first) {
                second = first;
                first = x;
            } else if (x > second && x != first) {
                second = x;
            }
        }
        if (second == Integer.MIN_VALUE)
            System.out.println("No second largest element");
        else
            System.out.println("Second largest = " + second);
    }

    static void removeDuplicates(int[] a) {
        int[] unique = new int[a.length];
        int count = 0;
        for (int x : a) {
            boolean found = false;
            for (int j = 0; j < count; j++) {
                if (unique[j] == x) {
                    found = true;
                    break;
                }
            }
            if (!found) unique[count++] = x;
        }
        System.out.print("Without duplicates: ");
        for (int i = 0; i < count; i++) System.out.print(unique[i] + " ");
        System.out.println();
    }

    static int[][] readMatrix(Scanner sc, int n) {
        int[][] m = new int[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                m[i][j] = sc.nextInt();
        return m;
    }

    static void printMatrix(int[][] m) {
        for (int[] row : m) {
            for (int x : row) System.out.print(x + "\t");
            System.out.println();
        }
    }

    static void matrixOperations(Scanner sc) {
        System.out.print("Enter size n of n x n matrices: ");
        int n = sc.nextInt();

        System.out.println("Enter
