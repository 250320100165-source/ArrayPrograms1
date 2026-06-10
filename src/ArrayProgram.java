import java.util.*;

public class ArrayPrograms {

    static Scanner sc = new Scanner(System.in);

    // Method to input integer array
    static int[] inputArray() {
        System.out.print("Enter size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        return arr;
    }

    // 1. Store characters and print in reverse order
    static void reverseCharacters() {
        System.out.print("Enter number of characters: ");
        int n = sc.nextInt();

        char[] ch = new char[n];

        System.out.println("Enter characters:");
        for (int i = 0; i < n; i++) {
            ch[i] = sc.next().charAt(0);
        }

        System.out.print("Reverse Order: ");
        for (int i = n - 1; i >= 0; i--) {
            System.out.print(ch[i] + " ");
        }
        System.out.println();
    }

    // 2. Print even index values
    static void evenIndexValues() {
        int[] arr = inputArray();

        System.out.print("Even Index Values: ");
        for (int i = 0; i < arr.length; i += 2) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    // 3. Print odd index values
    static void oddIndexValues() {
        int[] arr = inputArray();

        System.out.print("Odd Index Values: ");
        for (int i = 1; i < arr.length; i += 2) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    // 4. Print even elements
    static void evenElements() {
        int[] arr = inputArray();

        System.out.print("Even Elements: ");
        for (int num : arr) {
            if (num % 2 == 0)
                System.out.print(num + " ");
        }
        System.out.println();
    }

    // 5. Print odd elements
    static void oddElements() {
        int[] arr = inputArray();

        System.out.print("Odd Elements: ");
        for (int num : arr) {
            if (num % 2 != 0)
                System.out.print(num + " ");
        }
        System.out.println();
    }

    // 6. Sum of array elements
    static void sumOfArray() {
        int[] arr = inputArray();

        int sum = 0;
        for (int num : arr)
            sum += num;

        System.out.println("Sum = " + sum);
    }

    // 7. Sum of even index and odd index values
    static void evenOddIndexSum() {
        int[] arr = inputArray();

        int evenSum = 0, oddSum = 0;

        for (int i = 0; i < arr.length; i++) {
            if (i % 2 == 0)
                evenSum += arr[i];
            else
                oddSum += arr[i];
        }

        System.out.println("Even Index Sum = " + evenSum);
        System.out.println("Odd Index Sum = " + oddSum);
    }

    // 8. Sum of even elements
    static void evenElementsSum() {
        int[] arr = inputArray();

        int sum = 0;
        for (int num : arr) {
            if (num % 2 == 0)
                sum += num;
        }

        System.out.println("Even Elements Sum = " + sum);
    }

    // 9. Sum of odd elements
    static void oddElementsSum() {
        int[] arr = inputArray();

        int sum = 0;
        for (int num : arr) {
            if (num % 2 != 0)
                sum += num;
        }

        System.out.println("Odd Elements Sum = " + sum);
    }

    // 10. Print second last element
    static void secondLastElement() {
        int[] arr = inputArray();

        if (arr.length >= 2)
            System.out.println("Second Last Element = " + arr[arr.length - 2]);
        else
            System.out.println("Array must contain at least 2 elements.");
    }

    // Main Method
    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== ARRAY PROGRAMS PART-1 =====");
            System.out.println("1. Reverse Characters");
            System.out.println("2. Even Index Values");
            System.out.println("3. Odd Index Values");
            System.out.println("4. Even Elements");
            System.out.println("5. Odd Elements");
            System.out.println("6. Sum of Array");
            System.out.println("7. Even Index Sum & Odd Index Sum");
            System.out.println("8. Even Elements Sum");
            System.out.println("9. Odd Elements Sum");
            System.out.println("10. Second Last Element");
            System.out.println("0. Exit");

            System.out.print("Enter Choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1: reverseCharacters(); break;
                case 2: evenIndexValues(); break;
                case 3: oddIndexValues(); break;
                case 4: evenElements(); break;
                case 5: oddElements(); break;
                case 6: sumOfArray(); break;
                case 7: evenOddIndexSum(); break;
                case 8: evenElementsSum(); break;
                case 9: oddElementsSum(); break;
                case 10: secondLastElement(); break;
                case 0:
                    System.out.println("Thank You!");
                    System.exit(0);
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}