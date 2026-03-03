package PA303_7_1;

import java.util.Arrays;
import java.util.Scanner;

public class PA303_7_1_Array {

    public static void main(String[] args) {
        task1();
        task2();
        task3();
        task4();
        task5();
        task6();
        task7();
        task8();
        task9();
        task10();
        task11(); // interactive
    }

    // Task 1
    private static void task1() {
        System.out.println("\n--- Task 1 ---");
        int[] nums = new int[3];
        nums[0] = 1;
        nums[1] = 2;
        nums[2] = 3;

        System.out.println(nums[0]);
        System.out.println(nums[1]);
        System.out.println(nums[2]);
    }

    // Task 2
    private static void task2() {
        System.out.println("\n--- Task 2 ---");
        int[] arr = {13, 5, 7, 68, 2};
        int middleIndex = arr.length / 2; // for odd length arrays, this is the middle
        System.out.println(arr[middleIndex]); // should print 7
    }

    // Task 3
    private static void task3() {
        System.out.println("\n--- Task 3 ---");
        String[] colors = {"red", "green", "blue", "yellow"};
        System.out.println("Array length: " + colors.length);

        String[] copy = colors.clone();
        System.out.println("Cloned array: " + Arrays.toString(copy));
    }

    // Task 4
    private static void task4() {
        System.out.println("\n--- Task 4 ---");
        int[] nums = {10, 20, 30, 40, 50}; // any 5 integers

        System.out.println("First element (index 0): " + nums[0]);
        System.out.println("Last element (index length-1): " + nums[nums.length - 1]);

        // Accessing index = length causes ArrayIndexOutOfBoundsException
        try {
            System.out.println(nums[nums.length]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Exception when accessing nums[nums.length]: " + e);
        }

        // Assigning to index 5 (6th element) also causes ArrayIndexOutOfBoundsException
        try {
            nums[5] = 999;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Exception when assigning nums[5] = 999: " + e);
        }
    }

    // Task 5
    private static void task5() {
        System.out.println("\n--- Task 5 ---");
        int[] nums = new int[5];

        for (int i = 0; i < nums.length; i++) {
            nums[i] = i;
        }

        System.out.println(Arrays.toString(nums));
    }

    // Task 6
    private static void task6() {
        System.out.println("\n--- Task 6 ---");
        int[] nums = new int[5];

        for (int i = 0; i < nums.length; i++) {
            nums[i] = i * 2;
        }

        System.out.println(Arrays.toString(nums));
    }

    // Task 7
    private static void task7() {
        System.out.println("\n--- Task 7 ---");
        int[] nums = {5, 10, 15, 20, 25}; // any 5 elements
        int middleIndex = nums.length / 2; // 2 for length 5

        for (int i = 0; i < nums.length; i++) {
            if (i == middleIndex) continue;
            System.out.println(nums[i]);
        }
    }

    // Task 8
    private static void task8() {
        System.out.println("\n--- Task 8 ---");
        String[] items = {"one", "two", "three", "four", "five"};

        int middleIndex = items.length / 2; // 2
        // swap items[0] and items[middleIndex] WITHOUT making a new array
        String temp = items[0];
        items[0] = items[middleIndex];
        items[middleIndex] = temp;

        System.out.println(Arrays.toString(items));
    }

    // Task 9
    private static void task9() {
        System.out.println("\n--- Task 9 ---");
        int[] nums = {4, 2, 9, 13, 1, 0};

        Arrays.sort(nums);

        // Print like: 0, 1, 2, 4, 9, 13 (no brackets)
        System.out.print("Array in ascending order: ");
        for (int i = 0; i < nums.length; i++) {
            System.out.print(nums[i]);
            if (i < nums.length - 1) System.out.print(", ");
        }
        System.out.println();

        System.out.println("The smallest number is " + nums[0]);
        System.out.println("The biggest number is " + nums[nums.length - 1]);
    }

    // Task 10
    private static void task10() {
        System.out.println("\n--- Task 10 ---");
        // Use Object[] because Java arrays must be one type.
        Object[] mixed = {42, "apple", "banana", "cherry", 3.14};
        System.out.println(Arrays.toString(mixed));
    }

    // Task 11
    private static void task11() {
        System.out.println("\n--- Task 11 ---");

        Scanner sc = new Scanner(System.in);

        int count = 0;
        while (true) {
            System.out.println("How many favorite things do you have?");
            String input = sc.nextLine().trim();

            try {
                count = Integer.parseInt(input);
                if (count < 0) {
                    System.out.println("Please enter a number 0 or greater.");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }

        String[] favs = new String[count];

        for (int i = 0; i < favs.length; i++) {
            System.out.print("Enter your thing: ");
            favs[i] = sc.nextLine();
        }

        System.out.println("Your favorite things are:");
        for (String thing : favs) {
            System.out.print(thing + " ");
        }
        System.out.println();

        // Note: not closing Scanner attached to System.in to avoid issues in some IDEs.
    }
}