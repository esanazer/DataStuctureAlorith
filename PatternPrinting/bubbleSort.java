import java.util.Scanner;

import java.util.Arrays;

public class bubbleSort {
    public static void main(String[] args) {

        int[] arr = { 10, 20, 30, 40, 50 };
        System.out.println("The elements of Array before Sorting is " + Arrays.toString(arr));
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        System.out.println("The elements of Array after Sorting is " + Arrays.toString(arr));
    }
}
