 import java.util.Scanner;

public class BubbleSort_And_InsertionSort {

    public static void bubbleSort(int array[]) {
        int answer = array.length;

        for (int i = 0; i < array.length - 1; i++) {
            for (int j = 0; j < array.length-i-1; j++) {
                if (array[j] > array[j+1]) {
                    int temp = array[j];
                    array[j] = array[j+1];
                    array[j+1] = temp; 
                    }
                }
            }

        }

    public static void insertionSort(int array[]) {
        int answer = array.length;
        
        for (int i = 1; i < array.length; i++) {
            int temp = array[i];
            int j = i-1;

            while (j >= 0 && array[j] > temp) {
                array[j + 1] = array[j];
                j--;
            }
            array[j + 1] = temp;
        }
    }

    public static void printArray(int[] array) {
        for (int num1 : array) {
            System.out.print(num1 + " ");
        }
        System.out.println();
    }


    public static void main(String[] args) {
         Scanner input = new Scanner(System.in);

        System.out.println("Bubble Sort And Insertion Sort");
        System.out.println("-------------------------------");
        System.out.print("Enter the number of integers to sort: ");
        int answer = input.nextInt();  


        int[] arr1 = new int[answer];
        int[] arr2 = new int[answer];

        for (int i = 0; i < answer; i++) {
            arr1[i] = input.nextInt();
            arr2[i] = arr1[i];
        }

        bubbleSort(arr1);
        System.out.print("Bubble Sorted: ");
        printArray(arr1);

        insertionSort(arr2);
        System.out.print("Insertion Sorted: ");
        printArray(arr2);

        
    }
    }
