package Lab6ex2;

//Şefik Oğuzhan Cantürk
//240446032
//23.11.2026

public class ReverseArray {

    public static void reverseArray(int[] arr, int left, int right) {

        // stop if left reaches or passes right
        if (left >= right) {
            return;
        }

        // swap left and right elements
        int temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;

        // move pointers inward and call again
        reverseArray(arr, left + 1, right - 1);
    }

    public static void displayArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {

        // create numbers array
        int[] numbers = {10, 20, 30, 40, 50};

        System.out.println("Original array:");
        displayArray(numbers);

        // reverse the whole array
        reverseArray(numbers, 0, numbers.length - 1);

        System.out.println("Reversed array:");
        displayArray(numbers);
    }
}
