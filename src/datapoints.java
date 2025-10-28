import java.util.Random;
import java.util.Scanner;

public class Lab09_ArrayStuff {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random rnd = new Random();

        // Task 1: Declare an array of 100 ints
        int[] dataPoints = new int[100];
        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rnd.nextInt(100) + 1; // 1-100
        }
        for (int i = 0; i < dataPoints.length; i++) {
            System.out.print(dataPoints[i]);
            if (i < dataPoints.length - 1) System.out.print(" | ");
        }
        System.out.println();
        int sum = 0;
        for (int val : dataPoints) {
            sum += val;
        }
        double average = sum / (double)dataPoints.length;

        System.out.println("The sum of dataPoints is: " + sum);
        System.out.println("The average of dataPoints is: " + average);
        // Using Scanner here instead of SafeInput.getRangedInt for simplicity
        System.out.print("Enter a value to search for (1-100): ");
        int userVal = in.nextInt();
        while(userVal < 1 || userVal > 100) {
            System.out.print("Invalid. Enter a value between 1-100: ");
            userVal = in.nextInt();
        }
        int count = 0;
        for (int val : dataPoints) {
            if (val == userVal) count++;
        }
        System.out.println("The value " + userVal + " appears " + count + " times in the array.");
        System.out.print("Enter another value to search for (1-100): ");
        int searchVal = in.nextInt();
        while(searchVal < 1 || searchVal > 100) {
            System.out.print("Invalid. Enter a value between 1-100: ");
            searchVal = in.nextInt();
        }

        boolean found = false;
        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == searchVal) {
                System.out.println("The value " + searchVal + " was found at array index " + i);
                found = true;
                break;
            }
        }
        if (!found) System.out.println("The value " + searchVal + " was not found in the array.");
        int min = dataPoints[0];
        int max = dataPoints[0];

        for (int val : dataPoints) {
            if (val < min) min = val;
            if (val > max) max = val;
        }

        System.out.println("The minimum value in the array is: " + min);
        System.out.println("The maximum value in the array is: " + max);
        System.out.println("Average of dataPoints using getAverage method: " + getAverage(dataPoints));
    }

    public static double getAverage(int values[]) {
        int sum = 0;
        for (int val : values) sum += val;
        return sum / (double)values.length;
    }
}
