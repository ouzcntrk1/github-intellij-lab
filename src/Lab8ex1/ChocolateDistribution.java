package Lab8ex1;

//Şefik Oğuzhan Cantürk
//240446032
//07.12.2026

import java.util.Arrays;
import java.util.Scanner;

public class ChocolateDistribution {

    // TODO 1: Implement Merge Sort.
    public static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;

            // recursively sort left and right halves
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);

            // merge the sorted halves
            merge(arr, left, mid, right);
        }
    }

    // TODO 2: Merge two sorted subarrays.
    public static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        // temporary arrays
        int[] leftArr = new int[n1];
        int[] rightArr = new int[n2];

        // copy data into temporary arrays
        for (int i = 0; i < n1; i++) {
            leftArr[i] = arr[left + i];
        }
        for (int j = 0; j < n2; j++) {
            rightArr[j] = arr[mid + 1 + j];
        }

        // merge back into arr
        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (leftArr[i] <= rightArr[j]) {
                arr[k] = leftArr[i];
                i++;
            } else {
                arr[k] = rightArr[j];
                j++;
            }
            k++;
        }

        // copy remaining elements if any
        while (i < n1) {
            arr[k] = leftArr[i];
            i++;
            k++;
        }
        while (j < n2) {
            arr[k] = rightArr[j];
            j++;
            k++;
        }
    }

    // TODO 3: Find the minimum difference.
    public static int[] findMinDifference(int[] arr, int m) {
        int n = arr.length;

        if (m <= 0 || m > n) {
            return null;
        }

        // sort array first
        mergeSort(arr, 0, n - 1);

        int minDifference = Integer.MAX_VALUE;
        int startIndex = 0;

        // check every consecutive group of size m
        for (int i = 0; i <= n - m; i++) {
            int diff = arr[i + m - 1] - arr[i];

            if (diff < minDifference) {
                minDifference = diff;
                startIndex = i;
            }
        }

        // copy selected packets into result array
        int[] selected = new int[m];
        for (int i = 0; i < m; i++) {
            selected[i] = arr[startIndex + i];
        }

        return selected;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter total number of chocolate packets: ");
        int n = input.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter the chocolates in each packet:");
        for (int i = 0; i < n; i++) {
            arr[i] = input.nextInt();
        }

        System.out.print("Enter number of students: ");
        int m = input.nextInt();

        int[] result = findMinDifference(arr, m);

        if (result == null) {
            System.out.println("Invalid number of students.");
        } else {
            int minDiff = result[result.length - 1] - result[0];
            System.out.println("\nSelected packets: " + Arrays.toString(result));
            System.out.println("Minimum difference: " + minDiff);
        }

        input.close();
    }
}